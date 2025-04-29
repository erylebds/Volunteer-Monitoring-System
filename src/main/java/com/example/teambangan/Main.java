package com.example.teambangan;

import com.example.teambangan.Controllers.WrapperController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

import java.util.Objects;

public class Main extends Application {

    private Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Volunteer Monitoring Application");
        WrapperController wrapper = new WrapperController(this::maximize, this::minimize);
        Region wrapperView = wrapper.getView();
        wrapperView.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/css/stylesheet.css")).toString());
        stage.setScene(new Scene(wrapperView));
        stage.show();
    }

    private void maximize() {
        stage.setMaximized(true);
    }

    private void minimize() {
        stage.setMaximized(false);
    }

}
