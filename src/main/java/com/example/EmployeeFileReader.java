package com.example;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class EmployeeFileReader {

    public List<String> readEmployeeLines(Path file) throws IOException {
        try (Stream<String> lines = Files.lines(file, Charset.forName("UTF-8"))) {
            return lines.toList();
        }
    }
}
