
package edu.haramaya.cosc3053.Day33;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Day33Engine extends Application {

    // Student data storage
    private ObservableList<Student> students =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // 1. Create table
        TableView<Student> table = new TableView<>();

        TableColumn<Student, String> idColumn =
                new TableColumn<>("Student ID");

        TableColumn<Student, String> nameColumn =
                new TableColumn<>("Name");

        TableColumn<Student, String> departmentColumn =
                new TableColumn<>("Department");

        // 2. Connect columns to Student properties
        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentId"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        departmentColumn.setCellValueFactory(
                new PropertyValueFactory<>("department"));

        table.getColumns().addAll(
                idColumn, nameColumn, departmentColumn);

        table.setItems(students);

        // 3. Create input fields
        TextField idField = new TextField();
        idField.setPromptText("Student ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Student Name");

        TextField departmentField = new TextField();
        departmentField.setPromptText("Department");

        // 4. Create buttons
        Button addButton = new Button("Add Student");
        Button updateButton = new Button("Update Student");
        Button deleteButton = new Button("Delete Student");
        Button clearButton = new Button("Clear");

        Label messageLabel = new Label("Welcome to Student Manager");

        // 5. CREATE operation
        addButton.setOnAction(event -> {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || department.isEmpty()) {
                messageLabel.setText("Please fill in all fields.");
                return;
            }

            boolean idExists = students.stream()
                    .anyMatch(student ->
                            student.getStudentId().equalsIgnoreCase(id));

            if (idExists) {
                messageLabel.setText("Student ID already exists.");
                return;
            }

            Student student = new Student(id, name, department);

            students.add(student);

            messageLabel.setText("Student added successfully!");

            idField.clear();
            nameField.clear();
            departmentField.clear();
        });

        // 6. READ / SELECT operation
        table.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldStudent, selectedStudent) -> {

                    if (selectedStudent != null) {
                        idField.setText(selectedStudent.getStudentId());
                        nameField.setText(selectedStudent.getName());
                        departmentField.setText(selectedStudent.getDepartment());

                        idField.setEditable(false);
                        messageLabel.setText("Student selected.");
                    }
                });

        // 7. UPDATE operation
        updateButton.setOnAction(event -> {

            Student selectedStudent =
                    table.getSelectionModel().getSelectedItem();

            if (selectedStudent == null) {
                messageLabel.setText("Select a student first.");
                return;
            }

            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();

            if (name.isEmpty() || department.isEmpty()) {
                messageLabel.setText("Name and department cannot be empty.");
                return;
            }

            selectedStudent.setName(name);
            selectedStudent.setDepartment(department);

            table.refresh();

            messageLabel.setText("Student updated successfully!");

            table.getSelectionModel().clearSelection();
            idField.clear();
            nameField.clear();
            departmentField.clear();
            idField.setEditable(true);
        });

        // 8. DELETE operation
        deleteButton.setOnAction(event -> {

            Student selectedStudent =
                    table.getSelectionModel().getSelectedItem();

            if (selectedStudent == null) {
                messageLabel.setText("Select a student to delete.");
                return;
            }

            students.remove(selectedStudent);

            messageLabel.setText("Student deleted successfully!");

            idField.clear();
            nameField.clear();
            departmentField.clear();
            idField.setEditable(true);
        });

        // 9. CLEAR operation
        clearButton.setOnAction(event -> {

            table.getSelectionModel().clearSelection();

            idField.clear();
            nameField.clear();
            departmentField.clear();

            idField.setEditable(true);

            messageLabel.setText("Form cleared.");
        });

        // 10. Build layout
        HBox buttonBox = new HBox(10,
                addButton,
                updateButton,
                deleteButton,
                clearButton);

        VBox root = new VBox(12,
                new Label("JAVA FX STUDENT MANAGER"),
                new Label("Student ID:"),
                idField,
                new Label("Student Name:"),
                nameField,
                new Label("Department:"),
                departmentField,
                buttonBox,
                messageLabel,
                table);

        root.setPadding(new Insets(20));

        // 11. Configure table
        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        // 12. Sample data
        students.addAll(
                new Student("HU001", "Abebe", "Computer Science"),
                new Student("HU002", "Hana", "Information Technology"),
                new Student("HU003", "Kebede", "Information Systems")
        );

        // 13. Display application
        Scene scene = new Scene(root, 750, 600);

        stage.setTitle("Day 33 - Student Manager");
        stage.setScene(scene);
        stage.show();

        // 14. Console confirmation
        System.out.println(
                "=== DAY 33: MILESTONE 2 CAPSTONE — JAVAFX DESKTOP STUDENT MANAGER ===");
        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
