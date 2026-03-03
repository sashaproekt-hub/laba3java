module com.example.iteratorlab3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires metadata.extractor;  // ← добавляем эту строку

    exports com.example.iteratorlab3.slideshow.app;
    exports com.example.iteratorlab3.slideshow.controller;
    exports com.example.iteratorlab3.slideshow.model;

    opens com.example.iteratorlab3.slideshow.controller to javafx.fxml;
}