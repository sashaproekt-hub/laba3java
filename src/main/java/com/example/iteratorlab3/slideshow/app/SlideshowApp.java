package com.example.iteratorlab3.slideshow.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class SlideshowApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        System.out.println("=== ЗАПУСК ПРИЛОЖЕНИЯ ===");

        // ✅ Правильный путь к FXML
        String path = "/com/example/iteratorlab3/SlideshowView.fxml";
        System.out.println("Загружаем FXML: " + path);

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(path));

        BorderPane root = loader.load();
        Scene scene = new Scene(root);
        stage.setTitle("Слайд-шоу");
        stage.setScene(scene);
        stage.show();

        System.out.println("✅ Окно открыто");
    }

    public static void main(String[] args) {
        launch(args);
    }
}