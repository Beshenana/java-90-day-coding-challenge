
package edu.haramaya.cosc3053.Day29;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Day29Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 29.1: Initialize core UI controls

        Label titleLabel = new Label("Student Registration");

        Label nameLabel = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        CheckBox agreementBox = new CheckBox(
                "I confirm that the information is correct"
        );

        Button registerButton = new Button("Register");

        Label resultLabel = new Label("Enter your details.");

        // Arrange controls using GridPane
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        grid.add(titleLabel, 0, 0, 2, 1);

        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 1, 1);

        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);

        grid.add(agreementBox, 0, 3, 2, 1);
        grid.add(registerButton, 0, 4);
        grid.add(resultLabel, 0, 5, 2, 1);

        // TODO 29.2: Execute task logic and validate invariants

        registerButton.setOnAction(event -> {

            String studentName = nameField.getText();
            String studentEmail = emailField.getText();

            if (studentName.isBlank() || studentEmail.isBlank()) {
                resultLabel.setText("Please complete all fields.");
            } else if (!agreementBox.isSelected()) {
                resultLabel.setText("Please confirm your information.");
            } else {
                resultLabel.setText(
                        "Registration successful: " + studentName
                );

                System.out.println("Student: " + studentName);
                System.out.println("Email: " + studentEmail);
                System.out.println("Agreement: " + agreementBox.isSelected());
            }
        });

        // Validate that all controls exist
        if (grid.getChildren().size() != 8) {
            throw new IllegalStateException(
                    "Incorrect number of UI controls"
            );
        }

        if (nameField == null || emailField == null
                || registerButton == null || agreementBox == null) {
            throw new IllegalStateException("A UI control is missing");
        }

        // TODO 29.3: Output confirmation results

        System.out.println(
                "=== DAY 29: UI CONTROLS — LABELS, TEXTFIELDS, BUTTONS & CHECKBOXES ==="
        );

        System.out.println("Execution Completed Successfully.");

        Scene scene = new Scene(grid, 550, 350);

        stage.setTitle("Day 29 - Student Registration");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
