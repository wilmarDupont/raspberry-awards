package com.ptk.raspberryawards.service;

import com.ptk.raspberryawards.domain.Movie;
import com.ptk.raspberryawards.domain.Producer;
import com.ptk.raspberryawards.domain.calculator.IntervalAccumulator;
import com.ptk.raspberryawards.domain.dto.AwardIntervalResponseRestDTO;
import com.ptk.raspberryawards.domain.dto.ProducerAwardIntervalRestDTO;
import com.ptk.raspberryawards.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AwardService {

    private final MovieRepository movieRepository;

    public AwardService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public AwardIntervalResponseRestDTO getProducerAwardIntervalDTO() {
        final Map<String, List<Integer>> producerWinYearMap = this.createProducerWinYearMap();
        return this.calculateInterval(producerWinYearMap);
    }

    private AwardIntervalResponseRestDTO calculateInterval(final Map<String, List<Integer>> producerWinYearMap) {
        final var accumulator = new IntervalAccumulator();

        for (final Map.Entry<String, List<Integer>> entry : producerWinYearMap.entrySet()) {

            this.processProducerYears(
                    entry.getKey(),
                    entry.getValue(),
                    accumulator
            );
        }

        return accumulator.toResponse();
    }

    private Map<String, List<Integer>> createProducerWinYearMap() {
        final List<Movie> winnerList = this.movieRepository.findWinnerList();
        final Map<String, List<Integer>> producerWinYearListMap = new HashMap<>();

        for (final Movie movie : winnerList) {

            for (final Producer producer : movie.getProducerSet()) {

                producerWinYearListMap

                        .computeIfAbsent(
                                producer.getName(),
                                key -> new ArrayList<>()
                        )

                        .add(movie.getYear());
            }
        }

        return producerWinYearListMap;
    }

    private void processProducerYears(
            final String producerName,
            final List<Integer> yearList,
            final IntervalAccumulator accumulator
    ) {
        if (yearList.size() == 1) {
            return;
        }

        yearList.sort(Comparator.naturalOrder());

        for (int i = 0; i < yearList.size() - 1; i++) {
            int previousWin = yearList.get(i);
            int followingWin = yearList.get(i + 1);
            int interval = followingWin - previousWin;

            var dto = new ProducerAwardIntervalRestDTO(
                    followingWin,
                    interval,
                    previousWin,
                    producerName
            );

            accumulator.accumulate(dto);
        }
    }
}