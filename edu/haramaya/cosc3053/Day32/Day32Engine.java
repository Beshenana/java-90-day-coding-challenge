
package edu.haramaya.cosc3053.Day32;

import javafx.application.Application;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Day32Engine extends Application {

    @Override
    public void start(Stage stage) {

        // 32.1: Initialize core components

        // StringProperty stores observable text
        StringProperty studentName =
                new SimpleStringProperty("Abebe");

        // DoubleProperty stores observable decimal values
        DoubleProperty studentGPA =
                new SimpleDoubleProperty(3.50);

        // Create UI controls
        Label title = new Label("Student Information Form");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        TextField nameDisplay = new TextField();
        nameDisplay.setEditable(false);

        TextField gpaField = new TextField();
        TextField gpaDisplay = new TextField();

        // 32.2: Execute task logic and validate invariants

        // Bind studentName to nameField (bidirectional)
        nameField.textProperty().bindBidirectional(studentName);

        // nameDisplay follows studentName (unidirectional)
        nameDisplay.textProperty().bind(studentName);

// Two-way binding: changes in either side update the other
nameField.textProperty().bindBidirectional(studentName);

// One-way binding: the display follows studentName
nameDisplay.textProperty().bind(studentName);

        // Display GPA as a formatted value
        gpaDisplay.textProperty().bind(
                studentGPA.asString("%.2f")
        );

        // Create labels
        Label nameLabel = new Label("Student Name:");
        Label displayLabel = new Label("Name Display (One-way):");
        Label gpaLabel = new Label("Student GPA:");
        Label gpaDisplayLabel = new Label("GPA Display:");

        // Arrange components
        VBox root = new VBox(
                12,
                title,
                nameLabel,
                nameField,
                displayLabel,
                nameDisplay,
                gpaLabel,
                gpaField,
                gpaDisplayLabel,
                gpaDisplay
        );

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 400, 450);

        stage.setTitle("Day 32 - Reactive Property Bindings");
        stage.setScene(scene);
        stage.show();

        // 32.3: Output confirmation results
        System.out.println(
                "=== DAY 32: REACTIVE PROPERTY BINDINGS — STRINGPROPERTY & DOUBLEPROPERTY ==="
        );
        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
