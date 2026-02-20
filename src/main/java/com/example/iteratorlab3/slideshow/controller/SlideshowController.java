package com.example.iteratorlab3.slideshow.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.DirectoryChooser;
import com.example.iteratorlab3.slideshow.model.ImageCollection;
import com.example.iteratorlab3.slideshow.model.Iterator;
import com.example.iteratorlab3.slideshow.model.ImageLoader;

import java.io.File;

public class SlideshowController {

    @FXML
    private ImageView imageView;
    @FXML
    private StackPane imageContainer;
    @FXML
    private Label positionLabel;
    @FXML
    private ComboBox<String> filterCombo;
    @FXML
    private ComboBox<String> effectCombo;
    @FXML
    private Button openButton, firstButton, prevButton, nextButton, lastButton, playButton;

    private ImageCollection collection;
    private Iterator iterator;

    @FXML
    public void initialize() {
        filterCombo.getItems().addAll("Все изображения", "Только JPG", "Только PNG");
        filterCombo.getSelectionModel().select(0);

        effectCombo.getItems().addAll("Нет эффекта", "Исчезание", "Сдвиг", "Масштабирование");
        effectCombo.getSelectionModel().select(0);
    }

    @FXML
    private void handleOpenFolder() {
        DirectoryChooser dc = new DirectoryChooser();
        File dir = dc.showDialog(openButton.getScene().getWindow());
        if (dir != null) {
            collection = new ImageCollection(dir);
            iterator = collection.getIterator();
            updateImage();
            updatePositionLabel();
        }
    }

    @FXML
    private void handleFirst() {
        if (iterator == null) return;
        iterator.reset();
        updateImage();
        updatePositionLabel();
    }

    @FXML
    private void handlePrevious() {
        if (iterator == null) return;
        iterator.previous();
        updateImage();
        updatePositionLabel();
    }

    @FXML
    private void handleNext() {
        if (iterator == null) return;
        iterator.next();
        updateImage();
        updatePositionLabel();
    }

    @FXML
    private void handleLast() {
        if (iterator == null || collection == null) return;
        int lastIndex = collection.size() - 1;
        while (iterator.getCurrentIndex() != lastIndex) {
            iterator.next();
        }
        updateImage();
        updatePositionLabel();
    }

    @FXML
    private void handleAutoPlay() {
        System.out.println("Авто");
    }

    @FXML
    private void handleFilterChange() {
        System.out.println("Фильтр изменён");
    }

    private void updateImage() {
        if (iterator == null || collection == null) return;

        int currentIndex = iterator.getCurrentIndex();
        File currentFile = collection.getFile(currentIndex);

        if (currentFile != null) {
            Image image = ImageLoader.loadFromFile(currentFile);
            imageView.setImage(image);
        }
    }

    private void updatePositionLabel() {
        if (iterator == null || collection == null) return;
        int current = iterator.getCurrentIndex() + 1;
        int total = collection.size();
        positionLabel.setText(current + " из " + total);
    }
}
