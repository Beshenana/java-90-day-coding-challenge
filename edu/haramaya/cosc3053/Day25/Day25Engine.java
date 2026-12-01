
package edu.haramaya.cosc3053.Day25;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Day25Engine extends Application {

    @Override
    public void start(Stage stage) {

        Label message = new Label("Welcome to JavaFX!");

        StackPane root = new StackPane(message);

        Scene scene = new Scene(root, 400, 250);

        stage.setTitle("Day 25 - JavaFX Application");
        stage.setScene(scene);
        stage.show();

        System.out.println("=== DAY 25: OPENJFX BOOTSTRAPPING & APPLICATION LIFECYCLE ===");
        System.out.println("Execution Completed Successfully.");
    }
    public static void main(String[] args) {
        launch(args);
    }
}
