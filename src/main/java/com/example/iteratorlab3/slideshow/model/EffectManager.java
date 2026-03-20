package com.example.iteratorlab3.slideshow.model;

import javafx.animation.*;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class EffectManager {

    public static void applyEffect(String effectName, ImageView imageView) {
        if (effectName == null || effectName.equals("Нет эффекта")) {
            return;
        }

        switch (effectName) {
            case "Исчезание":
                playFade(imageView);
                break;
            case "Сдвиг":
                playTranslate(imageView);
                break;
            case "Масштабирование":
                playScale(imageView);
                break;
        }
    }

    private static void playFade(ImageView view) {
        FadeTransition ft = new FadeTransition(Duration.millis(400), view);
        ft.setFromValue(0.3);
        ft.setToValue(1.0);
        ft.play();
    }

    private static void playTranslate(ImageView view) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(400), view);
        tt.setFromX(-50);
        tt.setToX(0);
        tt.play();
    }

    private static void playScale(ImageView view) {
        ScaleTransition st = new ScaleTransition(Duration.millis(400), view);
        st.setFromX(0.8);
        st.setFromY(0.8);
        st.setToX(1.0);
        st.setToY(1.0);
        st.play();
    }
}