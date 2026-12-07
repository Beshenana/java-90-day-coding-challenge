package edu.haramaya.cosc3053.Day35;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;


public class Day35Engine extends Application {
    @Override 
     public void start(Stage stage){

        Button infButton=new Button("information Button");
        Button errorButton=new Button("show error");
        Button confirmButton=new Button("confirmation message");
        Button InputButton= new Button("Enter student");
        Label choosLabel= new Label ("choose an action");


        infButton.setOnAction(event -> {

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    alert.setTitle("Information");
    alert.setHeaderText("Registration Successful");
    alert.setContentText("Student registered successfully!");


    alert.showAndWait();


  


});

  errorButton.setOnAction(event -> {

    Alert alert = new Alert(Alert.AlertType.ERROR);

    alert.setTitle("Error");
    alert.setHeaderText("Registration Failed");
    alert.setContentText("Please enter valid student information.");

    alert.showAndWait();
});

confirmButton.setOnAction(event -> {

    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

    alert.setTitle("Confirmation");
    alert.setHeaderText("Delete Student");
    alert.setContentText("Are you sure you want to delete this student?");

    alert.showAndWait().ifPresent(response -> {

        choosLabel.setText("You selected: " + response);

    });
});

InputButton.setOnAction(event -> {

    TextInputDialog dialog = new TextInputDialog();

    dialog.setTitle("Student Registration");
    dialog.setHeaderText("Enter Student Name");
    dialog.setContentText("Name:");

    dialog.showAndWait().ifPresent(name -> {

      choosLabel.setText("Student Name: " + name);

    });
});

VBox root = new VBox(15,
        infButton,
        errorButton,
        confirmButton,
        InputButton,
        choosLabel
);

root.setPadding(new Insets(25));

Scene scene = new Scene(root, 400, 350);

stage.setTitle("Day 35 - Modal Dialogs");
stage.setScene(scene);
stage.show();

System.out.println(
    "=== DAY 35: MODAL DIALOGS — ALERT POPUPS & TEXTINPUTDIALOG ==="
);
System.out.println("Execution Completed Successfully.");

     }

     public static void main(String[] args) {
        launch(args);
     }

}
