package com.example.lab10.geometry;

import com.example.lab10.geometry2d.CircleFigure;
import com.example.lab10.geometry2d.RectangleFigure;
import com.example.lab10.geometry2d.TriangleFigure;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

import java.util.Random;

public class GeometryController {

    @FXML
    private Pane drawingPane;

    @FXML
    private Label statusLabel;

    private final Random random = new Random();

    private double dragOffsetX;
    private double dragOffsetY;
    private boolean dragging = false;

    @FXML
    public void initialize() {
        statusLabel.setText("Выберите фигуру для рисования");

        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(drawingPane.widthProperty());
        clip.heightProperty().bind(drawingPane.heightProperty());
        drawingPane.setClip(clip);
    }

    @FXML
    private void addCircle() {
        double radius = random.nextDouble(20, 55);

        CircleFigure circle = new CircleFigure(
                radius,
                randomColor()
        );

        addFigure(circle, radius * 2, radius * 2);

        statusLabel.setText("Добавлен круг");
    }

    @FXML
    private void addRectangle() {
        double width = random.nextDouble(50, 130);
        double height = random.nextDouble(40, 100);

        RectangleFigure rectangle = new RectangleFigure(
                width,
                height,
                randomColor()
        );

        addFigure(rectangle, width, height);

        statusLabel.setText("Добавлен прямоугольник");
    }

    @FXML
    private void addTriangle() {
        double size = random.nextDouble(60, 120);

        TriangleFigure triangle = new TriangleFigure(
                size,
                randomColor()
        );

        addFigure(triangle, size, size);

        statusLabel.setText("Добавлен треугольник");
    }

    private void addFigure(Shape figure, double width, double height) {

        double paneWidth = drawingPane.getWidth();
        double paneHeight = drawingPane.getHeight();

        if (paneWidth <= 0) paneWidth = 700;
        if (paneHeight <= 0) paneHeight = 450;

        double maxX = Math.max(0, paneWidth - width);
        double maxY = Math.max(0, paneHeight - height);

        double x = random.nextDouble() * maxX;
        double y = random.nextDouble() * maxY;

        figure.setLayoutX(x);
        figure.setLayoutY(y);

        figure.setOnMousePressed(this::handleMousePressed);
        figure.setOnMouseDragged(this::handleMouseDragged);
        figure.setOnMouseReleased(e -> dragging = false);
        figure.setOnMouseClicked(this::handleMouseClicked);

        drawingPane.getChildren().add(figure);
    }

    private Color randomColor() {
        return Color.color(
                random.nextDouble(),
                random.nextDouble(),
                random.nextDouble()
        );
    }

    private void handleMousePressed(MouseEvent event) {

        Shape figure = (Shape) event.getSource();

        if (event.getButton() == MouseButton.PRIMARY) {
            dragging = true;
            dragOffsetX = event.getSceneX() - figure.getLayoutX();
            dragOffsetY = event.getSceneY() - figure.getLayoutY();

            figure.toFront();

            statusLabel.setText("Фигура перемещается");
        }

        event.consume();
    }

    private void handleMouseDragged(MouseEvent event) {

        if (!dragging || event.getButton() != MouseButton.PRIMARY) {
            return;
        }

        Shape figure = (Shape) event.getSource();

        double newX = event.getSceneX() - dragOffsetX;
        double newY = event.getSceneY() - dragOffsetY;

        double maxX = Math.max(
                0,
                drawingPane.getWidth() - figure.getBoundsInParent().getWidth()
        );

        double maxY = Math.max(
                0,
                drawingPane.getHeight() - figure.getBoundsInParent().getHeight()
        );

        figure.setLayoutX(Math.max(0, Math.min(newX, maxX)));
        figure.setLayoutY(Math.max(0, Math.min(newY, maxY)));

        event.consume();
    }

    private void handleMouseClicked(MouseEvent event) {

        if (event.getButton() == MouseButton.SECONDARY) {

            Shape figure = (Shape) event.getSource();

            figure.setFill(randomColor());

            statusLabel.setText("Цвет фигуры изменён");
        }

        event.consume();
    }

    @FXML
    private void clearCanvas() {
        drawingPane.getChildren().clear();
        statusLabel.setText("Холст очищен");
    }
}
