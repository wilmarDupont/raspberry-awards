package com.ptk.raspberryawards.service;

import com.opencsv.CSVReader;
import com.ptk.raspberryawards.component.CSVFileReader;
import com.ptk.raspberryawards.component.CSVRecordParser;
import com.ptk.raspberryawards.domain.Movie;
import com.ptk.raspberryawards.domain.Producer;
import com.ptk.raspberryawards.repository.MovieRepository;
import com.ptk.raspberryawards.repository.ProducerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class CSVLoaderService implements ApplicationRunner {

    private final CSVFileReader csvFileReader;
    private final CSVRecordParser csvRecordParser;
    private final MovieRepository movieRepository;
    private final ProducerRepository producerRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        log.info("Início da carga de conteúdo do arquivo CSV.");

        try (final CSVReader reader = this.csvFileReader.createReader()) {
            String[] line;
            int count = 0;

            while ((line = reader.readNext()) != null) {

                if (line.length < this.csvRecordParser.minimumColumnCount()) {

                    log.warn("Linha ignorada por ter menos de {} colunas: {}",
                            this.csvRecordParser.minimumColumnCount(),
                            Arrays.toString(line)
                    );

                    continue;
                }

                final Movie movie = this.csvRecordParser.parseMovie(line);

                final List<String> producerNameList = this.csvRecordParser.parseProducerNames(
                        this.csvRecordParser.producerColumnValue(line)
                );

                for (final String name : producerNameList) {
                    final Producer producer = this.resolveProducer(name);
                    movie.addProducer(producer);
                }

                this.movieRepository.save(movie);
                count++;
            }

            log.info("Carga finalizada com {} filme(s) importado(s).", count);
        }
    }

    private Producer resolveProducer(final String name) {
        final String normalizedName = this.csvRecordParser.normalizeProducerName(name);

        return this.producerRepository.findByNameNormalized(normalizedName)

                .orElseGet(() -> {

                    final var newProducer = new Producer(
                            name,
                            normalizedName
                    );

                    return this.producerRepository.save(newProducer);
                });
    }
}