package com.ptk.raspberryawards.domain.dto;

import java.util.List;

public record AwardIntervalResponseRestDTO(
        List<ProducerAwardIntervalRestDTO> min,
        List<ProducerAwardIntervalRestDTO> max
) {
}