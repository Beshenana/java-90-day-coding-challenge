
package edu.haramaya.cosc3053.Day38;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.concurrent.Service;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Day38Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 38.1: Initialize core components

        Label taskLabel = new Label("Task: Ready");
        Label serviceLabel = new Label("Service: Ready");
        Label platformLabel = new Label("Platform: Ready");

        Button taskButton = new Button("Run Task");
        Button serviceButton = new Button("Run Service");
        Button platformButton = new Button("Run Platform.runLater");

        ProgressIndicator taskProgress = new ProgressIndicator();
        ProgressIndicator serviceProgress = new ProgressIndicator();

        taskProgress.setProgress(0);
        serviceProgress.setProgress(0);

        // TODO 38.2: Execute task logic and validate invariants

        // PART 1: TASK

        taskButton.setOnAction(event -> {

            taskButton.setDisable(true);

            Task<Void> task = new Task<>() {

                @Override
                protected Void call() throws Exception {

                    for (int i = 1; i <= 5; i++) {

                        Thread.sleep(1000);

                        updateMessage("Task processing: " + i + "/5");

                        updateProgress(i, 5);
                    }

                    return null;
                }
            };

            taskLabel.textProperty().bind(task.messageProperty());
            taskProgress.progressProperty().bind(task.progressProperty());

            task.setOnSucceeded(e -> {
                taskLabel.textProperty().unbind();
                taskLabel.setText("Task completed successfully!");
                taskButton.setDisable(false);
            });

            task.setOnFailed(e -> {
                taskLabel.textProperty().unbind();
                taskLabel.setText("Task failed!");
                taskButton.setDisable(false);
            });

            Thread thread = new Thread(task);
            thread.setDaemon(true);
            thread.start();
        });


        // PART 2: SERVICE

        Service<Void> service = new Service<>() {

            @Override
            protected Task<Void> createTask() {

                return new Task<>() {

                    @Override
                    protected Void call() throws Exception {

                        for (int i = 1; i <= 5; i++) {

                            Thread.sleep(1000);

                            updateMessage("Service processing: " + i + "/5");

                            updateProgress(i, 5);
                        }

                        return null;
                    }
                };
            }
        };

        serviceLabel.textProperty().bind(service.messageProperty());
        serviceProgress.progressProperty().bind(service.progressProperty());

        service.setOnSucceeded(event ->
            serviceLabel.setText("Service completed successfully!")
        );

        serviceButton.setOnAction(event -> {

            if (service.getState() == javafx.concurrent.Worker.State.READY) {
                service.start();
            } else {
                service.restart();
            }
        });


        // PART 3: PLATFORM.RUNLATER

        platformButton.setOnAction(event -> {

            platformButton.setDisable(true);

            platformLabel.setText("Platform task processing...");

            Thread backgroundThread = new Thread(() -> {

                try {
                    Thread.sleep(3000);

                    Platform.runLater(() -> {

                        platformLabel.setText(
                            "Platform.runLater completed!"
                        );

                        platformButton.setDisable(false);
                    });

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            backgroundThread.setDaemon(true);
            backgroundThread.start();
        });


        // Create the interface

        VBox root = new VBox(
            15,
            taskLabel,
            taskProgress,
            taskButton,
            serviceLabel,
            serviceProgress,
            serviceButton,
            platformLabel,
            platformButton
        );

        root.setPadding(new Insets(25));

        Scene scene = new Scene(root, 450, 550);

        stage.setTitle("Day 38 - Async GUI Tasks");
        stage.setScene(scene);
        stage.show();


        // TODO 38.3: Output confirmation results

        System.out.println(
            "=== DAY 38: ASYNC GUI TASKS — TASK, SERVICE & PLATFORM.RUNLATER ==="
        );

        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
