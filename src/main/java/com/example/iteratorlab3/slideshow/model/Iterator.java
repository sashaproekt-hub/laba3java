package com.example.iteratorlab3.slideshow.model;

public interface Iterator {
    boolean hasNext();
    Object next();
    Object previous();
    boolean hasPrevious();
    void reset();
    int getCurrentIndex();
}