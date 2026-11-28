
package edu.haramaya.cosc3053.day20;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Day20Engine {

    public static void main(String[] args) {

        System.out.println(
            "=== DAY 20: BYTE STREAMS — FILEINPUTSTREAM & FILEOUTPUTSTREAM ==="
        );

        String source = "day20-source.bin";
        String destination = "day20-copy.bin";

        // TODO 20.1: Initialize core components
        byte[] originalData = {65, 66, 67, 68, 69};

        // TODO 20.2: Execute task logic and validate invariants
        try (FileOutputStream output =
                 new FileOutputStream(source)) {

            output.write(originalData);

        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }

        try (
            FileInputStream input = new FileInputStream(source);
            FileOutputStream output = new FileOutputStream(destination)
        ) {
            int data;

            while ((data = input.read()) != -1) {
                output.write(data);
            }

            System.out.println("Bytes copied successfully.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            return;
        }

        // Validate copied file
        try (
            FileInputStream input = new FileInputStream(destination)
        ) {
            int count = 0;

            while (input.read() != -1) {
                count++;
            }

            System.out.println("Bytes in copied file: " + count);

        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }

        // TODO 20.3: Output confirmation results
        System.out.println("Execution Completed Successfully.");
    }
}
