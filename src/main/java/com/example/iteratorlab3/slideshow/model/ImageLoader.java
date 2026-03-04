package com.example.iteratorlab3.slideshow.model;

import javafx.scene.image.Image;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public final class ImageLoader {

    private ImageLoader() {
    }

    public static Image loadFromFile(File file) throws IOException {
        try (FileInputStream stream = new FileInputStream(file)) {
            return new Image(stream);
        }
    }
}