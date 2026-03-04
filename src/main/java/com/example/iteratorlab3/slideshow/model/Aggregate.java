package com.example.iteratorlab3.slideshow.model;

public interface Aggregate<T> {
    Iterator<T> getIterator();
}