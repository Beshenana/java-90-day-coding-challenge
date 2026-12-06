
package edu.haramaya.cosc3053.Day34;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Day34Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 34.1: Initialize core components

        // Create the main navigation bar
        MenuBar menuBar = new MenuBar();

        // Create menus
        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu helpMenu = new Menu("Help");

        // Add menus to MenuBar
        menuBar.getMenus().addAll(
                fileMenu,
                editMenu,
                helpMenu
        );

        // Create File menu items
        MenuItem newItem = new MenuItem("New");
        MenuItem exitItem = new MenuItem("Exit");

        fileMenu.getItems().addAll(
                newItem,
                new SeparatorMenuItem(),
                exitItem
        );

        // Create Edit menu items
        MenuItem clearItem = new MenuItem("Clear");
        editMenu.getItems().add(clearItem);

        // Create Help menu items
        MenuItem aboutItem = new MenuItem("About");
        helpMenu.getItems().add(aboutItem);

        // Create content label
        Label content = new Label("Welcome to Student Manager");

        // Create ContextMenu
        ContextMenu contextMenu = new ContextMenu();

        MenuItem refreshItem = new MenuItem("Refresh");
        MenuItem contextAboutItem = new MenuItem("About");

        contextMenu.getItems().addAll(
                refreshItem,
                contextAboutItem
        );

        // Attach ContextMenu to label
        content.setContextMenu(contextMenu);


        // TODO 34.2: Execute task logic and validate invariants

        // New action
        newItem.setOnAction(event -> {
            content.setText("New action selected!");
        });

        // Exit action
        exitItem.setOnAction(event -> {
            stage.close();
        });

        // Clear action
        clearItem.setOnAction(event -> {
            content.setText("");
        });

        // About action
        aboutItem.setOnAction(event -> {
            content.setText("Student Manager - Day 34");
        });

        // Refresh action
        refreshItem.setOnAction(event -> {
            content.setText("Student Manager refreshed!");
        });

        // Context About action
        contextAboutItem.setOnAction(event -> {
            content.setText("Student Manager - Day 34");
        });


        // Build layout
        VBox root = new VBox(10, menuBar, content);
        root.setPadding(new Insets(20));

        // Create scene
        Scene scene = new Scene(root, 600, 400);

        // Configure stage
        stage.setTitle("Day 34 - Navigation Systems");
        stage.setScene(scene);
        stage.show();


        // TODO 34.3: Output confirmation results

        System.out.println(
                "=== DAY 34: NAVIGATION SYSTEMS — MENUBAR, MENU & CONTEXTMENU ===");

        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
