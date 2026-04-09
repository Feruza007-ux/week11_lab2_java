package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ProfileCard extends Application {

    @Override
    public void start(Stage stage) {
        VBox root = new VBox();
        root.setSpacing(15);

        HBox header = new HBox();
        header.setStyle("-fx-background-color: #1A1A1A;");
        header.setPrefHeight(40);
        Label studentName = new Label("Feruza Toxirova");
        studentName.setTextFill(Color.WHITE);
        header.getChildren().add(studentName);
        header.setAlignment(Pos.CENTER_LEFT);

        GridPane info = new GridPane();
        info.setVgap(8);
        info.setHgap(15);
        info.addRow(0, new Label("Department:"), new Label("Computer Science"));
        info.addRow(1, new Label("Year:"), new Label("2nd Year"));
        info.addRow(2, new Label("GPA:"), new Label("3.8"));

        Label footer = new Label("New Uzbekistan University");
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: #D3D3D3;");
        footer.setMaxWidth(Double.MAX_VALUE);
        footer.setPrefHeight(30);

        root.getChildren().addAll(header, info, footer);

        Scene scene = new Scene(root, 400, 250);
        stage.setScene(scene);
        stage.setTitle("Student Profile Card");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
