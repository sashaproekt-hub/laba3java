package com.example.iteratorlab3.slideshow.model;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ImageCollection implements Aggregate {
    private List<File> files;
    private List<String> allowedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");

    public ImageCollection(File directory) {
        files = new ArrayList<>();
        if (directory.exists() && directory.isDirectory()) {
            File[] allFiles = directory.listFiles();
            if (allFiles != null) {
                for (File file : allFiles) {
                    if (isImageFile(file)) {
                        files.add(file);
                    }
                }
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
        // TODO: перезагрузить файлы с новым фильтром
    }

    public int size() {
        return files.size();
    }

    public File getFile(int index) {
        if (index >= 0 && index < files.size()) {
            return files.get(index);
        }
        return null;
    }

    @Override
    public Iterator getIterator() {
        return new ImageIterator();
    }

    private class ImageIterator implements Iterator {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return !files.isEmpty();
        }

        @Override
        public Object next() {
            if (files.isEmpty()) return null;
            currentIndex = (currentIndex + 1) % files.size();
            return files.get(currentIndex);
        }

        @Override
        public Object previous() {
            if (files.isEmpty()) return null;
            currentIndex = (currentIndex - 1 + files.size()) % files.size();
            return files.get(currentIndex);
        }

        @Override
        public boolean hasPrevious() {
            return !files.isEmpty();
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
    public void applyFilter(File directory, List<String> extensions) {
        this.allowedExtensions = extensions;
        files.clear();
        if (directory.exists() && directory.isDirectory()) {
            File[] allFiles = directory.listFiles();
            if (allFiles != null) {
                for (File file : allFiles) {
                    if (isImageFile(file)) {
                        files.add(file);
                    }
                }
            }
        }
    }
}
