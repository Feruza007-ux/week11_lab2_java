package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

public class RotatingEllipses extends Application {

    class MyPane extends Pane {

        @Override
        public void setWidth(double w) {
            super.setWidth(w);
            drawEllipses();
        }

        @Override
        public void setHeight(double h) {
            super.setHeight(h);
            drawEllipses();
        }

        private void drawEllipses() {
            getChildren().clear();
            double w = getWidth();
            double h = getHeight();

            for (int i = 0; i < 16; i++) {
                Ellipse e = new Ellipse(w/2, h/2, w/2 - 50, h/2 - 50);
                e.setFill(Color.WHITE);
                e.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
                e.setRotate(i * 11.25); // 180/16 = 11.25
                getChildren().add(e);
            }
        }
    }

    @Override
    public void start(Stage stage) {
        MyPane pane = new MyPane();
        pane.setPrefSize(500, 500);

        stage.setScene(new Scene(pane));
        stage.setTitle("Rotating Ellipses Demo");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
