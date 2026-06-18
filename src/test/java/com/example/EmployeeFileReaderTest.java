package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class EmployeeFileReaderTest {

    @TempDir
    Path tempDir;

    @Test
    public void readsEmployeeFileLinesWithUtf8Charset() throws Exception {
        Path file = tempDir.resolve("employee.txt");
        Files.write(file, List.of("Ana;900", "Bo;1000", "Cy;1200"), StandardCharsets.UTF_8);

        List<String> lines = new EmployeeFileReader().readEmployeeLines(file);

        assertEquals(List.of("Ana;900", "Bo;1000", "Cy;1200"), lines);
    }
}
