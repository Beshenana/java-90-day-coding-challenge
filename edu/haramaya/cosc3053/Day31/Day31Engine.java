package edu.haramaya.cosc3053.Day31;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;

import javafx.stage.Stage;

public class Day31Engine extends Application {

    // Store all student records
    private ObservableList<Student> students =
            FXCollections.observableArrayList();

    // Store records currently displayed in the table
    private ObservableList<Student> displayedStudents =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // TODO 31.1: Initialize core components

        // 1. Create ComboBox
        ComboBox<String> departmentBox = new ComboBox<>();

        departmentBox.getItems().addAll(
                "Computer Science",
                "Information Technology",
                "Information Systems"
        );

        departmentBox.setPromptText("Select Department");

        // 2. Create ListView
        ListView<String> courseList = new ListView<>();

        // 3. Create TableView
        TableView<Student> studentTable = new TableView<>();

        // 4. Create table columns
        TableColumn<Student, String> idColumn =
                new TableColumn<>("Student ID");

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentId")
        );

        TableColumn<Student, String> nameColumn =
                new TableColumn<>("Student Name");

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name")
        );

        TableColumn<Student, String> departmentColumn =
                new TableColumn<>("Department");

        departmentColumn.setCellValueFactory(
                new PropertyValueFactory<>("department")
        );

        studentTable.getColumns().addAll(
                idColumn,
                nameColumn,
                departmentColumn
        );

        // 5. Add student records
        students.addAll(
                new Student("HU001", "Abebe", "Computer Science"),
                new Student("HU002", "Hana", "Computer Science"),
                new Student("HU003", "Kebede", "Information Technology"),
                new Student("HU004", "Marta", "Information Systems"),
                new Student("HU005", "Dawit", "Information Technology")
        );

        // Connect ObservableList to TableView
        studentTable.setItems(displayedStudents);

        // TODO 31.2: Execute task logic

        // Change displayed records when department changes
        departmentBox.setOnAction(event -> {

            String selectedDepartment = departmentBox.getValue();

            displayedStudents.setAll(
                    students.filtered(student ->
                            student.getDepartment().equals(selectedDepartment)
                    )
            );

            // Update courses according to selected department
            if (selectedDepartment.equals("Computer Science")) {

                courseList.getItems().setAll(
                        "Java Programming",
                        "Data Structures",
                        "Database Systems"
                );

            } else if (selectedDepartment.equals("Information Technology")) {

                courseList.getItems().setAll(
                        "Networking",
                        "Web Development",
                        "Cybersecurity"
                );

            } else if (selectedDepartment.equals("Information Systems")) {

                courseList.getItems().setAll(
                        "System Analysis",
                        "Business Information Systems",
                        "Project Management"
                );
            }
        });

        // TODO 31.3: Output confirmation results
        Label title = new Label("Student Roster Management");
        Label departmentLabel = new Label("Select Department:");

        HBox selectionArea = new HBox(
                10,
                departmentLabel,
                departmentBox
        );

        VBox root = new VBox(
                15,
                title,
                selectionArea,
                new Label("Available Courses:"),
                courseList,
                new Label("Student Records:"),
                studentTable
        );

        root.setStyle("-fx-padding: 20;");

        Scene scene = new Scene(root, 700, 550);

        stage.setTitle("Day 31 - Advanced UI Controls");
        stage.setScene(scene);
        stage.show();

        // Select default department
        departmentBox.setValue("Computer Science");

        System.out.println(
                "=== DAY 31: ADVANCED UI CONTROLS — COMBOBOX, LISTVIEW & TABLEVIEW ==="
        );

        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}