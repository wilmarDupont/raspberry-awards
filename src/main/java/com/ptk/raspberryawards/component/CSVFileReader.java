package com.ptk.raspberryawards.component;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.ptk.raspberryawards.config.CSVProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class CSVFileReader {

    private final CSVProperties csvProperties;
    private final ResourceLoader resourceLoader;

    public CSVReader createReader() throws IOException {
        final var fileProperties = this.csvProperties.file();
        final var resource = this.resourceLoader.getResource(fileProperties.path());

        final var inputStreamReader = new InputStreamReader(
                resource.getInputStream(),
                StandardCharsets.UTF_8
        );

        return new CSVReaderBuilder(inputStreamReader)
                .withCSVParser(this.createParser())
                .withSkipLines(fileProperties.skipLines())
                .build();
    }

    private CSVParser createParser() {

        return new CSVParserBuilder()
                .withSeparator(this.csvProperties.file().delimiter())
                .withIgnoreQuotations(true)
                .build();
    }
}