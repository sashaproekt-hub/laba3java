package com.example.iteratorlab3.slideshow.model;

public interface Iterator<T> {

    boolean hasNext();

    T next();

    boolean hasPrevious();

    T previous();

    void reset();

    int getCurrentIndex();
}