package com.example.teambangan.Views;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;

public class WrapperView implements Builder<Region> {

    private final BorderPane wrapper;

    public WrapperView() {
        wrapper = new BorderPane();
    }

    @Override
    public Region build() {
        return wrapper;
    }

    public void setCenter(Region view) {
        wrapper.setCenter(view);
    }

}
