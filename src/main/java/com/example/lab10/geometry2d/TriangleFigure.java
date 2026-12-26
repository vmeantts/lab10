package com.example.lab10.geometry2d;

import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class TriangleFigure extends Polygon {

    public TriangleFigure(double size, Color color) {
        super(
                size / 2, 0,
                0, size,
                size, size
        );

        setFill(color);
        setStroke(Color.BLACK);
        setStrokeWidth(1.5);
    }
}
