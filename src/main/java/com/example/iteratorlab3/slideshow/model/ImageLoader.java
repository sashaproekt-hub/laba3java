package com.example.iteratorlab3.slideshow.model;

import javafx.scene.image.Image;
import java.io.File;
import java.io.FileInputStream;

public class ImageLoader {
    public static Image loadFromFile(File file) {
        try (FileInputStream stream = new FileInputStream(file)) {
            return new Image(stream);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}