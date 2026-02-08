package com.ptk.raspberryawards.domain.dto;

public record ProducerAwardIntervalRestDTO(
        int followingWin,
        int interval,
        int previousWin,
        String producer
) {
}