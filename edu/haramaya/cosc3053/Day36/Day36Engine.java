package edu.haramaya.cosc3053.Day36;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day36Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 36.1: Create the JavaFX components

        Button saveButton = new Button("Save Student");
        Button cancelButton = new Button("Cancel");

        Label title = new Label("Student Manager");

        VBox root = new VBox(15, title, saveButton, cancelButton);


        Scene scene = new Scene(root, 450, 350);
    scene.getStylesheets().add(
    getClass().getResource("day36.css").toExternalForm()
);

        stage.setTitle("Day 36 - CSS Styling");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}