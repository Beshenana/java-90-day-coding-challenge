package edu.haramaya.cosc3053.Day30;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day30Engine extends Application {

    private Button registerButton;
    private Button clearButton;
    private Button exitButton;

    @Override
    public void start(Stage stage) {

        registerButton = new Button("Register");
        clearButton = new Button("Clear");
        exitButton = new Button("Exit");

        // One shared event handler
        EventHandler<ActionEvent> handler = event -> {

            if (event.getSource() == registerButton) {

                registerStudent();

            } else if (event.getSource() == clearButton) {

                clearForm();

            } else if (event.getSource() == exitButton) {

                stage.close();

            }
        };

        // Connect all buttons to the same handler
        registerButton.setOnAction(handler);
        clearButton.setOnAction(handler);
        exitButton.setOnAction(handler);

        VBox root = new VBox(15);
        root.getChildren().addAll(
                registerButton,
                clearButton,
                exitButton
        );

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Day 30 - Event Handling");
        stage.setScene(scene);
        stage.show();
    }

    private void registerStudent() {
        System.out.println("Student registered!");
    }

    private void clearForm() {
        System.out.println("Form cleared!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}