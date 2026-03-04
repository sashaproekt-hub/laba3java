package com.example.iteratorlab3.slideshow.model;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ImageCollection implements Aggregate<File> {

    private final List<File> files = new ArrayList<>();
    private List<String> allowedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");
    private File directory;

    public ImageCollection(File directory) {
        this.directory = directory;
        loadFiles();
    }

    private void loadFiles() {
        files.clear();
        File[] allFiles = directory.listFiles();

        for (File file : allFiles) {
            if (isImageFile(file)) {
                files.add(file);
            }
        }
    }

    private boolean isImageFile(File file) {
        String name = file.getName().toLowerCase();
        for (String ext : allowedExtensions) {
            if (name.endsWith("." + ext)) {
                return true;
            }
        }
        return false;
    }

    public void setFilter(List<String> extensions) {
        this.allowedExtensions = extensions;
        loadFiles();
    }

    public void applyFilter(File directory, List<String> extensions) {
        this.directory = directory;
        this.allowedExtensions = extensions;
        loadFiles();
    }

    public int size() {
        return files.size();
    }

    public File getFile(int index) {
        return files.get(index);
    }

    @Override
    public Iterator<File> getIterator() {
        return new ImageIterator();
    }

    private class ImageIterator implements Iterator<File> {

        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < files.size() - 1;
        }

        @Override
        public File next() {
            currentIndex = (currentIndex + 1) % files.size();
            return files.get(currentIndex);
        }

        @Override
        public boolean hasPrevious() {
            return currentIndex > 0;
        }

        @Override
        public File previous() {
            currentIndex = (currentIndex - 1 + files.size()) % files.size();
            return files.get(currentIndex);
        }

        @Override
        public void reset() {
            currentIndex = 0;
        }

        @Override
        public int getCurrentIndex() {
            return currentIndex;
        }
    }
}