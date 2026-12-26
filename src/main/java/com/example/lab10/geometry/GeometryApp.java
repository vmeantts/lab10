package com.example.lab10.geometry;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GeometryApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/geometry.fxml")
        );

        Scene scene = new Scene(loader.load(), 850, 600);

        stage.setTitle("Геометрические фигуры");
        stage.setScene(scene);
        stage.setMinWidth(550);
        stage.setMinHeight(400);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
