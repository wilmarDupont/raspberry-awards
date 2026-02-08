package com.ptk.raspberryawards.component;

import com.ptk.raspberryawards.config.CSVProperties;
import com.ptk.raspberryawards.config.CSVProperties.ColumnProperties;
import com.ptk.raspberryawards.config.CSVProperties.ColumnProperties.IndexProperties;
import com.ptk.raspberryawards.config.ProducerNameNormalization;
import com.ptk.raspberryawards.domain.Movie;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CSVRecordParser {

    private final CSVProperties csvProperties;

    private ColumnProperties columns;
    private IndexProperties indexes;
    private ProducerNameNormalization normalization;
    private Pattern producerDelimiterPattern;

    private static final String DELIMITER = "|";

    @PostConstruct
    private void init() {
        this.columns = this.csvProperties.columns();
        this.indexes = this.columns.indexes();
        this.normalization = this.csvProperties.parser().producerNameNormalization();

        final var regex = this.csvProperties.parser().producerDelimiterList().stream()
                .map(Pattern::quote)
                .collect(Collectors.joining(DELIMITER));

        this.producerDelimiterPattern = Pattern.compile(regex);
    }

    public int minimumColumnCount() {
        return this.columns.minimumCount();
    }

    public Movie parseMovie(final String[] line) {
        final int year = Integer.parseInt(line[this.indexes.year()].trim());
        final String title = line[this.indexes.title()].trim();
        final String studios = line[this.indexes.studios()].trim();

        final boolean winner = line.length > this.indexes.winner()
                && this.columns.winnerFlag().equalsIgnoreCase(line[this.indexes.winner()].trim());

        return new Movie(
                studios,
                title,
                winner,
                year
        );
    }

    public List<String> parseProducerNames(final String producersData) {

        return Arrays.stream(this.producerDelimiterPattern.split(producersData))
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .toList();
    }

    public String normalizeProducerName(final String name) {

        return switch (this.normalization) {
            case UPPERCASE -> name.toUpperCase();
            case LOWERCASE -> name.toLowerCase();
            case NONE -> name;
        };
    }

    public String producerColumnValue(final String[] line) {
        return line[this.indexes.producer()];
    }
}