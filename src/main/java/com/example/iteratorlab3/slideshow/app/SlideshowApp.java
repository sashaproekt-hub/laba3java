
package com.example.iteratorlab3.slideshow.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class SlideshowApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        System.out.println("=== ДИАГНОСТИКА ===");

        String path ="/com/example/iteratorlab3/SlideshowView.fxml";
        System.out.println("Ищем FXML по пути: " + path);

        // Пробуем получить ресурс
        java.net.URL resource = getClass().getResource(path);
        System.out.println("Ресурс найден: " + resource);

        if (resource == null) {
            System.out.println("ОШИБКА: FXML файл не найден!");
            System.out.println("Проверь, что файл лежит в src/main/resources" + path);
            return;
        }

        FXMLLoader loader = new FXMLLoader(resource);
        BorderPane root = loader.load();
        Scene scene = new Scene(root);
        stage.setTitle("Слайд-шоу");
        stage.setScene(scene);
        stage.show();

        System.out.println("Программа успешно запущена!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
