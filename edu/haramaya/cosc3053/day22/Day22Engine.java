
package edu.haramaya.cosc3053.day22;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class Day22Engine {

    public static void main(String[] args) {

        // TODO 22.1: Initialize core components
        String fileName = "student.ser";

        Student student = new Student(
                "Abebe",
                3.8,
                "secret123"
        );

        // TODO 22.2: Execute task logic and validate invariants
        try {
            // Serialize the student object
            try (ObjectOutputStream output =
                     new ObjectOutputStream(
                         new FileOutputStream(fileName))) {

                output.writeObject(student);
            }

            // Deserialize the student object
            Student restoredStudent;

            try (ObjectInputStream input =
                     new ObjectInputStream(
                         new FileInputStream(fileName))) {

                restoredStudent = (Student) input.readObject();
            }

            // Validate restored information
            if (!restoredStudent.getName().equals("Abebe")) {
                throw new IllegalStateException("Name validation failed.");
            }

            if (restoredStudent.getGpa() != 3.8) {
                throw new IllegalStateException("GPA validation failed.");
            }

            if (restoredStudent.getPassword() != null) {
                throw new IllegalStateException("Transient validation failed.");
            }

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Serialization failed.", e);
        }

        // TODO 22.3: Output confirmation results
        System.out.println("=== DAY 22: OBJECT SERIALIZATION & TRANSIENCE ===");
        System.out.println("Execution Completed Successfully.");
    }
}
