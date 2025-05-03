package com.example.teambangan.Views;

import javafx.beans.binding.Bindings;
import javafx.beans.property.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class GUI {

    public static void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.show();
    }

    public static void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }

    public static Node createSpacer() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return spacer;
    }

    public static Node createPasswordInputRow(StringProperty boundProperty, int maxWidth) {
        PasswordField passwordField = new PasswordField();
        passwordField.textProperty().bindBidirectional(boundProperty);
        HBox results = new HBox(5, new Label("Password:"), createSpacer(), passwordField);
        results.setMaxWidth(maxWidth);
        results.setAlignment(Pos.CENTER);
        return results;
    }

    public static Node createInputRow(String label, StringProperty boundProperty, int maxWidth) {
        TextField textField = new TextField();
        textField.textProperty().bindBidirectional(boundProperty);
        HBox results = new HBox(5, new Label(label), createSpacer(), textField);
        results.setMaxWidth(maxWidth);
        results.setAlignment(Pos.CENTER);
        return results;
    }

    public static Node createInputRow(String label, Node inputNode, int maxWidth) {
        HBox results = new HBox(5, new Label(label), createSpacer(), inputNode);
        results.setMaxWidth(maxWidth);
        results.setAlignment(Pos.CENTER);
        return results;
    }

    public static Region createVBox(int spacing, Insets padding, Pos alignment, Node... nodes) {
        VBox results = new VBox(spacing);
        for (Node node : nodes) {
            results.getChildren().add(node);
        }
        results.setAlignment(alignment);
        results.setPadding(padding);
        return results;
    }

    public static Node createHeader(Node leftNode, Node rightNode) {
        HBox header = new HBox(leftNode, createSpacer(), rightNode);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(10, 30, 10, 30));
        header.getStyleClass().add("header-background");
        return header;
    }

    public static Node createMainHeading(String text, StringProperty boundProperty) {
        Label results = new Label();
        results.textProperty().bind(Bindings.concat(text, boundProperty));
        results.getStyleClass().add("label-heading1");
        return results;
    }

    public static Node createSubHeading(String text) {
        Label results = new Label(text);
        results.getStyleClass().add("label-heading2");
        return results;
    }

    public static Node createButton(String text, Runnable function) {
        Button results = new Button(text);
        results.setOnAction(e -> function.run());
        return results;
    }

    public static Node createButton(String text, Runnable function, String styleClass) {
        Button results = new Button(text);
        results.getStyleClass().add(styleClass);
        results.setOnAction(e -> function.run());
        return results;
    }

    public static void showDialog(String title, Region content, String buttonText, Runnable operation) {
        Stage dialog = new Stage();

        HBox buttons = new HBox(10, createButton(buttonText, operation), createButton("Close", dialog::close, "secondary-button"));
        buttons.setAlignment(Pos.CENTER);
        ((VBox) content).getChildren().add(buttons);

        VBox dialogView = new VBox(10, content);
        dialogView.getStylesheets().add(Objects.requireNonNull(GUI.class.getResource("/css/stylesheet.css")).toString());

        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setScene(new Scene(dialogView));
        dialog.setTitle(title);
        dialog.setResizable(false);
        dialog.showAndWait();
    }

    public static Region createCenterPane(Node... nodes) {
        VBox results = new VBox(10);
        for (Node node : nodes) {
            results.getChildren().add(node);
        }
        results.setAlignment(Pos.TOP_LEFT);
        results.setPadding(new Insets(20));
        results.getStyleClass().add("primary-background");
        return results;
    }

    public static Region createNavPanel(Node... nodes) {
        VBox results = new VBox(10);
        for (Node node : nodes) {
            results.getChildren().add(node);
        }
        results.setAlignment(Pos.TOP_CENTER);
        results.setPadding(new Insets(20));
        results.getStyleClass().add("nav-pane-background");
        return results;
    }

    public static Node createNavButton(String text, List<BooleanProperty> tabProperties, Runnable swapContent, boolean clicked) {
        BooleanProperty clickedProperty = new SimpleBooleanProperty(clicked);
        tabProperties.add(clickedProperty);
        Button results = new Button(text);
        results.disableProperty().bind(clickedProperty);
        results.setMinSize(200, 45);
        results.setMaxSize(200, 45);
        results.setOnAction(e -> {
            clickedProperty.set(true);
            swapContent.run();
            for (BooleanProperty tabProperty : tabProperties) {
                if (clickedProperty != tabProperty) {
                    tabProperty.set(false);
                }
            }
        });
        return results;
    }

    public static Node createBoundLabel(StringProperty boundProperty) {
        Label results = new Label();
        results.textProperty().bind(boundProperty);
        return results;
    }

    public static Node createBoundLabelRow(String label, StringProperty boundProperty) {
        HBox results = new HBox(new Label(label), createSpacer(), createBoundLabel(boundProperty));
        results.setAlignment(Pos.CENTER);
        results.setMaxWidth(300);
        return results;
    }

    public static Node createBoundLabelInt(String label, IntegerProperty boundProperty) {
        Label value = new Label();
        value.textProperty().bind(boundProperty.asString());
        HBox results = new HBox(new Label(label), createSpacer(), value);
        results.setAlignment(Pos.CENTER);
        results.setMaxWidth(300);
        return results;
    }

    public static Node createBoundLabelRowDate(String label, ObjectProperty<LocalDate> boundProperty) {
        Label boundLabel = new Label();
        boundLabel.textProperty().bind(boundProperty.asString());
        HBox results = new HBox(new Label(label), createSpacer(), boundLabel);
        results.setAlignment(Pos.CENTER);
        results.setMaxWidth(300);
        return results;
    }

}
