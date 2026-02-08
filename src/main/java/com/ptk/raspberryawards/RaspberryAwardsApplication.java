package com.ptk.raspberryawards;

import com.ptk.raspberryawards.config.CSVProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableConfigurationProperties(CSVProperties.class)
@EnableJpaAuditing
@SpringBootApplication
public class RaspberryAwardsApplication {

    public static void main(String[] args) {
        SpringApplication.run(RaspberryAwardsApplication.class, args);
    }
}
