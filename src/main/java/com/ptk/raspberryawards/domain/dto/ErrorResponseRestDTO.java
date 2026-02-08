package com.ptk.raspberryawards.domain.dto;

import java.time.LocalDateTime;

public record ErrorResponseRestDTO(
        String message,
        int status,
        LocalDateTime timestamp
) {

    public ErrorResponseRestDTO(int status, String message) {

        this(
                message,
                status,
                LocalDateTime.now()
        );
    }
}
