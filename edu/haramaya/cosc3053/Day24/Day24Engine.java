
package edu.haramaya.cosc3053.Day24;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day24Engine {

    public static void main(String[] args) {

        // TODO 24.1: Initialize core components
        Path directory = Path.of("day24-data");
        Path inputFile = directory.resolve("students.csv");
        Path outputFile = directory.resolve("cs-students.csv");

        String sampleData = """
                name,department,gpa
                Abebe,Computer Science,3.8
                Kebede,Information Technology,2.9
                Almaz,Computer Science,3.6
                Hana,Software Engineering,3.9
                """;

        int processedCount = 0;

        try {
            Files.createDirectories(directory);

            if (!Files.exists(inputFile)) {
                Files.writeString(inputFile, sampleData);
            }

            // TODO 24.2: Read, filter, transform and write
            try (BufferedReader reader =
                         Files.newBufferedReader(inputFile);
                 BufferedWriter writer =
                         Files.newBufferedWriter(outputFile)) {

                String header = reader.readLine();

                if (header == null || !header.equals("name,department,gpa")) {
                    throw new IllegalStateException("Invalid CSV header.");
                }

                writer.write(header);
                writer.newLine();

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] fields = line.split(",", -1);

                    if (fields.length != 3) {
                        throw new IllegalArgumentException(
                                "Invalid CSV record: " + line);
                    }

                    String name = fields[0].trim();
                    String department = fields[1].trim();
                    double gpa = Double.parseDouble(fields[2].trim());

                    // Filter
                    if (department.equals("Computer Science")) {

                        // Transform
                        String transformedName = name.toUpperCase();

                        // Write result
                        writer.write(
                                transformedName + "," +
                                department + "," + gpa
                        );
                        writer.newLine();

                        processedCount++;
                    }
                }
            }

            // Validate results
            if (!Files.exists(outputFile)) {
                throw new IllegalStateException("Output file was not created.");
            }

            if (processedCount != 2) {
                throw new IllegalStateException(
                        "Unexpected number of processed records.");
            }

        } catch (IOException e) {
            throw new RuntimeException("CSV processing failed.", e);
        }

        // TODO 24.3: Output confirmation results
        System.out.println("=== DAY 24: FILE I/O SYNTHESIS — STREAMING CSV PROCESSOR ENGINE ===");
        System.out.println("Execution Completed Successfully.");
    }
}
