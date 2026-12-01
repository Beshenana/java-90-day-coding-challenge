
package edu.haramaya.cosc3053.Day28;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Day28Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 28.1: Initialize GridPane and form components

        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        Label nameLabel = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        Label departmentLabel = new Label("Department:");

        ComboBox<String> departmentBox = new ComboBox<>();
        departmentBox.getItems().addAll(
                "Computer Science",
                "Information Technology",
                "Software Engineering"
        );
        departmentBox.setPromptText("Select department");

        Button registerButton = new Button("Register");

        // TODO 28.1: Arrange components in rows and columns

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);

        grid.add(departmentLabel, 0, 2);
        grid.add(departmentBox, 1, 2);

        grid.add(registerButton, 0, 3);

        // Make Register button span two columns
        GridPane.setColumnSpan(registerButton, 2);

        // Center the Register button
        GridPane.setHalignment(registerButton, javafx.geometry.HPos.CENTER);

        Scene scene = new Scene(grid, 550, 350);

        stage.setTitle("Day 28 - GridPane Registration Form");
        stage.setScene(scene);

        // TODO 28.2: Validate GridPane structure

        if (grid.getChildren().size() != 7) {
            throw new IllegalStateException("Incorrect number of GridPane components");
        }

        if (GridPane.getColumnSpan(registerButton) != 2) {
            throw new IllegalStateException("Register button must span two columns");
        }

        if (!grid.getChildren().contains(nameField)
                || !grid.getChildren().contains(emailField)
                || !grid.getChildren().contains(departmentBox)) {
            throw new IllegalStateException("Form components are missing");
        }

        // TODO 28.3: Output confirmation results

        System.out.println(
                "=== DAY 28: GRID LAYOUT PANES — GRIDPANE 2D MATRIX FORM LAYOUTS ==="
        );

        System.out.println("Execution Completed Successfully.");

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
