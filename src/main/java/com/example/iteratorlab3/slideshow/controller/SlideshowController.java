package com.example.iteratorlab3.slideshow.controller;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.DirectoryChooser;
import javafx.stage.Window;
import javafx.util.Duration;

import com.example.iteratorlab3.slideshow.model.ImageCollection;
import com.example.iteratorlab3.slideshow.model.Iterator;
import com.example.iteratorlab3.slideshow.model.ImageLoader;
import com.example.iteratorlab3.slideshow.model.ImageMetadataExtractor;
import com.example.iteratorlab3.slideshow.model.EffectManager;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class SlideshowController {

    @FXML private TextArea metadataArea;
    @FXML private ImageView imageView;
    @FXML private StackPane imageContainer;
    @FXML private Label positionLabel;
    @FXML private ComboBox<String> filterCombo;
    @FXML private ComboBox<String> effectCombo;
    @FXML private Button openButton, firstButton, prevButton, nextButton, lastButton, playButton;
    @FXML private Button rotateLeftButton, rotateRightButton;

    private ImageCollection collection;
    private Iterator<File> iterator;
    private File currentDirectory;
    private Timeline timeline;

    @FXML
    public void initialize() {
        filterCombo.getItems().addAll("Все изображения", "Только JPG", "Только PNG");
        filterCombo.getSelectionModel().select(0);

        effectCombo.getItems().addAll("Нет эффекта", "Исчезание", "Сдвиг", "Масштабирование");
        effectCombo.getSelectionModel().select(0);

        setNavigationButtonsDisabled(true);
    }

    @FXML
    private void handleRotateLeft() {
        imageView.setRotate(imageView.getRotate() - 90);
    }

    @FXML
    private void handleRotateRight() {
        imageView.setRotate(imageView.getRotate() + 90);
    }

    @FXML
    private void handleOpenFolder() {
        DirectoryChooser dc = new DirectoryChooser();
        Window window = openButton.getScene().getWindow();
        File selectedDir = dc.showDialog(window);

        if (selectedDir == null) return;

        currentDirectory = selectedDir;
        collection = new ImageCollection(selectedDir);
        iterator = collection.getIterator();

        if (timeline != null) {
            timeline.stop();
            playButton.setText("▶ Авто");
        }

        if (collection.size() == 0) {
            imageView.setImage(null);
            positionLabel.setText("0 из 0");
            setNavigationButtonsDisabled(true);
            return;
        }

        updateImage();
        updatePositionLabel();
        setNavigationButtonsDisabled(false);
    }

    @FXML
    private void handleFirst() {
        iterator.reset();
        updateImageWithEffect();
    }

    @FXML
    private void handlePrevious() {
        //iterator.previous();
        iterator.previous();
        updateImageWithEffect();
    }

    @FXML
    private void handleNext() {
        //iterator.next();
        iterator.next();
        updateImageWithEffect();
    }

    @FXML
    private void handleLast() {
        int lastIndex = collection.size() - 1;
        while (iterator.getCurrentIndex() != lastIndex) {
            iterator.next();
        }
        updateImageWithEffect();
    }

    @FXML
    private void handleAutoPlay() {
        if (timeline != null && timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.stop();
            playButton.setText("▶ Авто");
            return;
        }

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(2), e -> handleNext())
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
        playButton.setText("⏸ Пауза");
    }

    @FXML
    private void handleFilterChange() {
        if (collection == null) return;

        String selected = filterCombo.getValue();
        List<String> extensions;

        switch (selected) {
            case "Только JPG":
                extensions = Arrays.asList("jpg", "jpeg");
                break;
            case "Только PNG":
                extensions = Arrays.asList("png");
                break;
            default:
                extensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");
        }

        collection.applyFilter(currentDirectory, extensions);
        iterator = collection.getIterator();

        if (collection.size() == 0) {
            imageView.setImage(null);
            positionLabel.setText("0 из 0");
            setNavigationButtonsDisabled(true);
            return;
        }

        updateImageWithEffect();
        setNavigationButtonsDisabled(false);
    }

    private void updateImage() {
        File currentFile = collection.getFile(iterator.getCurrentIndex());

        try {
            Image image = ImageLoader.loadFromFile(currentFile);
            imageView.setImage(image);
            imageView.setRotate(0);

            String metadata = ImageMetadataExtractor.extractMetadata(currentFile);
            metadataArea.setText(metadata);
        } catch (Exception e) {
            // Если нужно — можно вывести в UI, например:
            metadataArea.setText("Ошибка загрузки изображения:\n" + e.getMessage());
            imageView.setImage(null);
        }

        updatePositionLabel();
    }

    private void updateImageWithEffect() {
        updateImage();

        EffectManager.applyEffect(effectCombo.getValue(), imageView);
    }

    private void updatePositionLabel() {
        int current = iterator.getCurrentIndex() + 1;
        int total = collection.size();
        positionLabel.setText(current + " из " + total);
    }

    private void setNavigationButtonsDisabled(boolean disabled) {
        firstButton.setDisable(disabled);
        prevButton.setDisable(disabled);
        nextButton.setDisable(disabled);
        lastButton.setDisable(disabled);
        playButton.setDisable(disabled);
        rotateLeftButton.setDisable(disabled);
        rotateRightButton.setDisable(disabled);
    }
}