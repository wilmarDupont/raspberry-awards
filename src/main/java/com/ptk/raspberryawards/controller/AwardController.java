package com.ptk.raspberryawards.controller;

import com.ptk.raspberryawards.domain.dto.AwardIntervalResponseRestDTO;
import com.ptk.raspberryawards.service.AwardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/awards")
@Tag(name = "Awards", description = "Consulta de prêmios Golden Raspberry Awards")
public class AwardController {

    private final AwardService awardService;

    public AwardController(final AwardService awardService) {
        this.awardService = awardService;
    }

    @Operation(summary = "Obtém intervalos de prêmios entre produtores")
    @GetMapping("/producers/intervals")
    public ResponseEntity<AwardIntervalResponseRestDTO> getProducerAwardIntervals() {
        final AwardIntervalResponseRestDTO response = this.awardService.getProducerAwardIntervalDTO();
        return ResponseEntity.ok(response);
    }
}
