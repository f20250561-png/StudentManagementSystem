
package com.sms.utils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {

    public static void saveReport(String report, String fileName)
            throws IOException {

        Path directory = Path.of("reports");

        Files.createDirectories(directory);

        Path filePath = directory.resolve(fileName);

        try (BufferedWriter writer =
                Files.newBufferedWriter(filePath)) {

            writer.write(report);
        }

        System.out.println(
            "Report saved successfully: " + filePath.toAbsolutePath()
        );
    }
}
