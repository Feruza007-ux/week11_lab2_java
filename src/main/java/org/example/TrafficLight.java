package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    public void start(Stage primaryStage) {

        Circle firstLight = new Circle();
        firstLight.setRadius(30);
        firstLight.setFill(Color.RED);
        firstLight.setStroke(Color.DARKGRAY);
        firstLight.setStrokeWidth(2);

        Circle secondLight = new Circle();
        secondLight.setRadius(30);
        secondLight.setFill(Color.YELLOW);
        secondLight.setStroke(Color.DARKGRAY);
        secondLight.setStrokeWidth(2);
        secondLight.setOpacity(0.3);

        Circle thirdLight = new Circle();
        thirdLight.setRadius(30);
        thirdLight.setFill(Color.GREEN);
        thirdLight.setStroke(Color.DARKGRAY);
        thirdLight.setStrokeWidth(2);
        thirdLight.setOpacity(0.3);

        Text message = new Text("Stop");
        message.setFont(Font.font("Verdana", FontWeight.BOLD, 18));

        VBox layout = new VBox();
        layout.setSpacing(5);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().add(firstLight);
        layout.getChildren().add(secondLight);
        layout.getChildren().add(thirdLight);
        layout.getChildren().add(message);

        Scene myScene = new Scene(layout, 200, 300);
        myScene.setFill(Color.DARKGRAY);

        primaryStage.setTitle("Traffic Signal");
        primaryStage.setScene(myScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

