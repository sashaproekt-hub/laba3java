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

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.example.iteratorlab3.slideshow.model.ImageMetadataExtractor;

public class SlideshowController {
    @FXML
    private TextArea metadataArea;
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
    @FXML
    private Button rotateLeftButton, rotateRightButton;

    private ImageCollection collection;
    private Iterator iterator;
    private File currentDirectory;
    private Timeline timeline;

    @FXML
    public void initialize() {
        System.out.println("=== INITIALIZE ===");

        // Настройка фильтров
        filterCombo.getItems().addAll("Все изображения", "Только JPG", "Только PNG");
        filterCombo.getSelectionModel().select(0);

        // Настройка эффектов
        effectCombo.getItems().addAll("Нет эффекта", "Исчезание", "Сдвиг", "Масштабирование");
        effectCombo.getSelectionModel().select(0);

        // Блокировка кнопок до выбора папки
        setNavigationButtonsDisabled(true);
    }
    @FXML
    private void handleRotateLeft() {
        if (imageView.getImage() == null) return;
        imageView.setRotate(imageView.getRotate() - 90);
    }

    @FXML
    private void handleRotateRight() {
        if (imageView.getImage() == null) return;
        imageView.setRotate(imageView.getRotate() + 90);
    }

    @FXML
    private void handleOpenFolder() {
        System.out.println("🔥 handleOpenFolder ВЫЗВАН!");

        DirectoryChooser dc = new DirectoryChooser();
        Window window = openButton.getScene().getWindow();
        File selectedDir = dc.showDialog(window);

        if (selectedDir != null) {
            System.out.println("✅ Выбрана папка: " + selectedDir.getAbsolutePath());
            currentDirectory = selectedDir;

            collection = new ImageCollection(selectedDir);
            iterator = collection.getIterator();

            if (collection.size() > 0) {
                updateImage();
                updatePositionLabel();
                setNavigationButtonsDisabled(false);
            } else {
                System.out.println("❌ В папке нет изображений");
                imageView.setImage(null);
                positionLabel.setText("0 из 0");
                setNavigationButtonsDisabled(true);
            }
        } else {
            System.out.println("❌ Папка не выбрана");
        }
    }

    @FXML
    private void handleFirst() {
        if (iterator == null || collection == null) return;
        iterator.reset();
        updateImageWithEffect();
        updatePositionLabel();
    }

    @FXML
    private void handlePrevious() {
        if (iterator == null || collection == null) return;
        iterator.previous();
        updateImageWithEffect();
        updatePositionLabel();
    }

    @FXML
    private void handleNext() {
        if (iterator == null || collection == null) return;
        iterator.next();
        updateImageWithEffect();
        updatePositionLabel();
    }

    @FXML
    private void handleLast() {
        if (iterator == null || collection == null) return;
        int lastIndex = collection.size() - 1;
        while (iterator.getCurrentIndex() != lastIndex) {
            iterator.next();
        }
        updateImageWithEffect();
        updatePositionLabel();
    }

    @FXML
    private void handleAutoPlay() {
        if (collection == null || collection.size() == 0) return;

        if (timeline != null && timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.stop();
            playButton.setText("▶ Авто");
        } else {
            timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
                handleNext();
            }));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();
            playButton.setText("⏸ Пауза");
        }
    }

    @FXML
    private void handleFilterChange() {
        if (collection == null || currentDirectory == null) return;

        String selected = filterCombo.getValue();
        List<String> extensions = new ArrayList<>();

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

        // Применяем фильтр
        collection.applyFilter(currentDirectory, extensions);
        iterator = collection.getIterator();

        if (collection.size() > 0) {
            updateImageWithEffect();
            updatePositionLabel();
            setNavigationButtonsDisabled(false);
        } else {
            imageView.setImage(null);
            positionLabel.setText("0 из 0");
            setNavigationButtonsDisabled(true);
        }
    }

    private void updateImage() {
        if (iterator == null || collection == null) return;

        int currentIndex = iterator.getCurrentIndex();
        File currentFile = collection.getFile(currentIndex);

        if (currentFile != null) {
            // ✅ ОДИН РАЗ объявляем переменную
            Image image = ImageLoader.loadFromFile(currentFile);
            imageView.setImage(image);
            imageView.setRotate(0); // сбрасываем поворот

            // Добавляем метаданные
            String metadata = ImageMetadataExtractor.extractMetadata(currentFile);
            metadataArea.setText(metadata);
        }
    }

    private void updateImageWithEffect() {
        updateImage();

        String effect = effectCombo.getValue();
        if (effect == null || "Нет эффекта".equals(effect)) return;

        switch (effect) {
            case "Исчезание":
                FadeTransition ft = new FadeTransition(Duration.millis(400), imageView);
                ft.setFromValue(0.3);
                ft.setToValue(1.0);
                ft.play();
                break;

            case "Сдвиг":
                TranslateTransition tt = new TranslateTransition(Duration.millis(400), imageView);
                tt.setFromX(-50);
                tt.setToX(0);
                tt.setCycleCount(1);
                tt.play();
                break;

            case "Масштабирование":
                ScaleTransition st = new ScaleTransition(Duration.millis(400), imageView);
                st.setFromX(0.8);
                st.setFromY(0.8);
                st.setToX(1.0);
                st.setToY(1.0);
                st.play();
                break;
        }
    }

    private void updatePositionLabel() {
        if (iterator == null || collection == null) return;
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