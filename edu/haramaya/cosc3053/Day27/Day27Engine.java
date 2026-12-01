
package edu.haramaya.cosc3053.Day27;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day27Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 27.1: Initialize layout panes

        // Top: Header
        Label heading = new Label("Student Management System");
        HBox topPane = new HBox(heading);

        // Left: Navigation
        Button dashboardButton = new Button("Dashboard");
        Button studentsButton = new Button("Students");
        Button settingsButton = new Button("Settings");

        VBox leftPane = new VBox(10);
        leftPane.getChildren().addAll(
                dashboardButton,
                studentsButton,
                settingsButton
        );

        // Center: Main content
        Label nameLabel = new Label("Student Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        Button addButton = new Button("Add Student");

        VBox centerPane = new VBox(15);
        centerPane.getChildren().addAll(
                nameLabel,
                nameField,
                addButton
        );

        // Bottom: Action buttons
        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");

        HBox bottomPane = new HBox(10);
        bottomPane.getChildren().addAll(saveButton, cancelButton);

        // Main BorderPane
        BorderPane root = new BorderPane();

        root.setTop(topPane);
        root.setLeft(leftPane);
        root.setCenter(centerPane);
        root.setBottom(bottomPane);

        root.setPrefSize(650, 400);

        Scene scene = new Scene(root, 650, 400);

        stage.setTitle("Day 27 - Responsive Layout Panes");
        stage.setScene(scene);

        // TODO 27.2: Validate layout structure

        if (root.getTop() != topPane) {
            throw new IllegalStateException("Top layout is incorrect");
        }

        if (root.getLeft() != leftPane) {
            throw new IllegalStateException("Left layout is incorrect");
        }

        if (root.getCenter() != centerPane) {
            throw new IllegalStateException("Center layout is incorrect");
        }

        if (root.getBottom() != bottomPane) {
            throw new IllegalStateException("Bottom layout is incorrect");
        }

        if (leftPane.getChildren().size() != 3) {
            throw new IllegalStateException("Navigation layout is incorrect");
        }

        // TODO 27.3: Output confirmation results

        System.out.println(
                "=== DAY 27: RESPONSIVE LAYOUT PANES — VBOX, HBOX & BORDERPANE ==="
        );
        System.out.println("Execution Completed Successfully.");

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
