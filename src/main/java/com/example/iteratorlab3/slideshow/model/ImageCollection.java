package com.example.iteratorlab3.slideshow.model;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class ImageCollection implements Aggregate<File> {

    private final ArrayDeque<File> files = new ArrayDeque<>();
    private List<String> allowedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");
    private File directory;

    public ImageCollection(File directory) {
        this.directory = directory;
        loadFiles();
    }

    private void loadFiles() {
        files.clear();
        File[] allFiles = directory.listFiles();
        if (allFiles == null) return;

        files.addAll(Arrays.stream(allFiles)
                .filter(f -> allowedExtensions.stream().anyMatch(e -> f.getName().toLowerCase().endsWith("." + e)))
                .collect(Collectors.toList()));
    }

    public int size() { return files.size(); }
    public File getFile(int index) {
        return new ArrayList<>(files).get(index);
    }

    public void applyFilter(File directory, List<String> extensions) {
        this.directory = directory;
        this.allowedExtensions = extensions;
        loadFiles();
    }

    @Override
    public Iterator<File> getIterator() { return new ImageIterator(); }

    private class ImageIterator implements Iterator<File> {
        private int currentIndex = 0;

        @Override public boolean hasNext() { return !files.isEmpty(); }

        @Override
        public File next() {
            currentIndex = (currentIndex + 1) % files.size();
            return getFile(currentIndex);
        }

        @Override public boolean hasPrevious() { return !files.isEmpty(); }

        @Override
        public File previous() {
            currentIndex = (currentIndex - 1 + files.size()) % files.size();
            return getFile(currentIndex);
        }

        @Override public void reset() { currentIndex = 0; }
        @Override public int getCurrentIndex() { return currentIndex; }
    }
}