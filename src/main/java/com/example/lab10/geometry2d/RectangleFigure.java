package com.example.lab10.geometry2d;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class RectangleFigure extends Rectangle {

    public RectangleFigure(double width, double height, Color color) {
        super(width, height, color);

        setStroke(Color.BLACK);
        setStrokeWidth(1.5);
    }
}
