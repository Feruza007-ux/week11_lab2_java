package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {

    @Override
    public void start(Stage stage) {

        double r = 0.3;
        double g = 0.5;
        double b = 0.8;

        Rectangle rect = new Rectangle(200, 200, new Color(r, g, b, 1));

        Text red = new Text("R: " + r);
        Text green = new Text("G: " + g);
        Text blue = new Text("B: " + b);
        Text hex = new Text("#4D80CC");

        VBox root = new VBox(10, rect, red, green, blue, hex);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 300, 400);
        stage.setTitle("Color Mixer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
