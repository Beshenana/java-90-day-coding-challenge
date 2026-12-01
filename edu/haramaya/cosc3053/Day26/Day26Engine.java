package edu.haramaya.cosc3053.Day26;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day26Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 26.1: Initialize Stage, Scene and Scene Graph

        Label title = new Label("Day 26: Scene Graph");
        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");

        HBox buttonRow = new HBox(10);
        buttonRow.getChildren().addAll(saveButton, cancelButton);

        VBox root = new VBox(15);
        root.getChildren().addAll(title, buttonRow);

        Scene scene = new Scene(root, 500, 300);

        stage.setTitle("Day 26 - Stage and Scene Graph");
        stage.setScene(scene);

        // TODO 26.2: Validate the hierarchy

        if (stage.getScene() != scene) {
            throw new IllegalStateException("Stage does not contain the expected Scene");
        }

        if (scene.getRoot() != root) {
            throw new IllegalStateException("Scene root is incorrect");
        }

        if (title.getParent() != root || buttonRow.getParent() != root) {
            throw new IllegalStateException("VBox parent-child relationship is incorrect");
        }

        if (saveButton.getParent() != buttonRow
                || cancelButton.getParent() != buttonRow) {
            throw new IllegalStateException("HBox parent-child relationship is incorrect");
        }

        // TODO 26.3: Output confirmation results

        System.out.println("=== DAY 26: STAGE, SCENE & SCENE GRAPH TOPOLOGY ===");
        System.out.println("Execution Completed Successfully.");

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
