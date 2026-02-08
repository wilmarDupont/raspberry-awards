package com.ptk.raspberryawards.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "custom.csv")
public record CSVProperties(
        ColumnProperties columns,
        FileProperties file,
        ParserProperties parser
) {

    public record ColumnProperties(
            IndexProperties indexes,
            int minimumCount,
            String winnerFlag
    ) {

        public record IndexProperties(
                int producer,
                int studios,
                int title,
                int winner,
                int year
        ) {
        }
    }

    public record FileProperties(
            Character delimiter,
            String path,
            int skipLines
    ) {
    }

    public record ParserProperties(
            List<String> producerDelimiterList,
            ProducerNameNormalization producerNameNormalization
    ) {
    }
}