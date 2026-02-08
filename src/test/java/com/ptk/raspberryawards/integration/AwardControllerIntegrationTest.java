package com.ptk.raspberryawards.integration;

import com.ptk.raspberryawards.domain.dto.AwardIntervalResponseRestDTO;
import com.ptk.raspberryawards.domain.dto.ProducerAwardIntervalRestDTO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class AwardControllerIntegrationTest {

    private static final String ENDPOINT = "/api/awards/producers/intervals";

    @Autowired
    private TestRestTemplate restTemplate;

    private ResponseEntity<AwardIntervalResponseRestDTO> response;

    @BeforeAll
    void setUp() {
        this.response = this.restTemplate.getForEntity(
                ENDPOINT,
                AwardIntervalResponseRestDTO.class
        );
    }

    @Test
    void shouldReturnOkWithValidStructure() {
        assertThat(this.response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(this.response.getBody()).isNotNull();
        assertThat(this.response.getBody().min()).isNotNull().isNotEmpty();
        assertThat(this.response.getBody().max()).isNotNull().isNotEmpty();
    }

    @Test
    void shouldReturnJoelSilverAsMinInterval() {
        assertThat(this.response.getBody()).isNotNull();

        assertThat(this.response.getBody().min()).anyMatch(dto ->

                dto.producer().equals("Joel Silver")
                        && dto.interval() == 1
                        && dto.previousWin() == 1990
                        && dto.followingWin() == 1991
        );
    }

    @Test
    void shouldReturnMatthewVaughnAsMaxInterval() {
        assertThat(this.response.getBody()).isNotNull();

        assertThat(this.response.getBody().max()).anyMatch(dto ->

                dto.producer().equals("Matthew Vaughn")
                        && dto.interval() == 13
                        && dto.previousWin() == 2002
                        && dto.followingWin() == 2015
        );
    }

    @Test
    void shouldHaveConsistentIntervals() {
        assertThat(this.response.getBody()).isNotNull();

        this.assertIntervalsAreConsistent(this.response.getBody().min());
        this.assertIntervalsAreConsistent(this.response.getBody().max());
    }

    @Test
    void shouldHaveMinLessThanOrEqualToMax() {
        assertThat(this.response.getBody()).isNotNull();

        int minInterval = this.response.getBody().min().getFirst().interval();
        int maxInterval = this.response.getBody().max().getFirst().interval();

        assertThat(minInterval).isLessThanOrEqualTo(maxInterval);
    }

    @Test
    void shouldHaveUniformIntervalsWithinEachList() {
        assertThat(this.response.getBody()).isNotNull();

        this.assertAllIntervalsEqual(this.response.getBody().min());
        this.assertAllIntervalsEqual(this.response.getBody().max());
    }

    @Test
    void shouldReturnNotFoundForNonExistentEndpoint() {

        ResponseEntity<Map> response = this.restTemplate.getForEntity(
                "/api/awards/nonexistent",
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void shouldReturnMethodNotAllowedForPost() {

        ResponseEntity<Map> response = this.restTemplate.exchange(
                ENDPOINT,
                HttpMethod.POST,
                null,
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.METHOD_NOT_ALLOWED);
    }

    @Test
    void shouldReturnMethodNotAllowedForDelete() {

        ResponseEntity<Map> response = this.restTemplate.exchange(
                ENDPOINT,
                HttpMethod.DELETE,
                null,
                Map.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.METHOD_NOT_ALLOWED);
    }

    private void assertAllIntervalsEqual(final List<ProducerAwardIntervalRestDTO> list) {

        if (list.size() > 1) {
            int expected = list.getFirst().interval();
            assertThat(list).allMatch(dto -> dto.interval() == expected);
        }
    }

    private void assertIntervalsAreConsistent(final List<ProducerAwardIntervalRestDTO> list) {

        for (ProducerAwardIntervalRestDTO dto : list) {
            assertThat(dto.followingWin() - dto.previousWin())
                    .as("Intervalo de %s: %d - %d", dto.producer(), dto.followingWin(), dto.previousWin())
                    .isEqualTo(dto.interval());
        }
    }
}