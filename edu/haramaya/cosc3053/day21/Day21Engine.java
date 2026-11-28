
package edu.haramaya.cosc3053.day21;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Day21Engine {

    public static void main(String[] args) {

        String fileName = "day21-students.txt";

        System.out.println("=== DAY 21: CHARACTER STREAMS ===");

        // TODO 1: Write student names into the file
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(fileName))) {

            writer.write("Abebe");
            writer.newLine();

            writer.write("Kebede");
            writer.newLine();

            writer.write("Almaz");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return;
        }

        // TODO 2 and 3: Read the file and count students
        int count = 0;

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println("Student: " + line);
                count++;
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // TODO 4: Display total students
        System.out.println("Total students: " + count);

        System.out.println("Execution Completed Successfully.");
    }
}
