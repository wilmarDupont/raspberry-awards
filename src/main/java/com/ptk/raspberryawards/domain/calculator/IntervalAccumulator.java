package com.ptk.raspberryawards.domain.calculator;

import com.ptk.raspberryawards.domain.dto.AwardIntervalResponseRestDTO;
import com.ptk.raspberryawards.domain.dto.ProducerAwardIntervalRestDTO;

import java.util.ArrayList;
import java.util.List;

public class IntervalAccumulator {

    private int currentMax = Integer.MIN_VALUE;
    private int currentMin = Integer.MAX_VALUE;

    private final List<ProducerAwardIntervalRestDTO> maxList = new ArrayList<>();
    private final List<ProducerAwardIntervalRestDTO> minList = new ArrayList<>();

    public void accumulate(final ProducerAwardIntervalRestDTO dto) {
        this.trackMin(dto);
        this.trackMax(dto);
    }

    public AwardIntervalResponseRestDTO toResponse() {

        return new AwardIntervalResponseRestDTO(
                this.minList,
                this.maxList
        );
    }

    private void trackMax(final ProducerAwardIntervalRestDTO dto) {

        if (dto.interval() > this.currentMax) {
            this.currentMax = dto.interval();
            this.maxList.clear();
            this.maxList.add(dto);

        } else if (dto.interval() == this.currentMax) {
            this.maxList.add(dto);
        }
    }

    private void trackMin(final ProducerAwardIntervalRestDTO dto) {

        if (dto.interval() < this.currentMin) {
            this.currentMin = dto.interval();
            this.minList.clear();
            this.minList.add(dto);

        } else if (dto.interval() == this.currentMin) {
            this.minList.add(dto);
        }
    }
}