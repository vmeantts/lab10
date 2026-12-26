package com.example.lab10.geometry2d;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class CircleFigure extends Circle {

    public CircleFigure(double radius, Color color) {
        super(radius, color);

        setCenterX(radius);
        setCenterY(radius);
        setStroke(Color.BLACK);
        setStrokeWidth(1.5);
    }
}
