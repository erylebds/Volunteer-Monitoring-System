package com.example.teambangan.Views;

import com.example.teambangan.Model.Volunteer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;

import java.util.Objects;

public class VolProfileView implements Builder<Region> {

    private final Volunteer model;
    private final Volunteer editedModel;
    private final Runnable updateProfile;

    public VolProfileView(Volunteer model, Volunteer editedModel, Runnable updateProfile) {
        this.model = model;
        this.editedModel = editedModel;
        this.updateProfile = updateProfile;
    }

    @Override
    public Region build() {
        VBox results = new VBox(5, createProfileHeader(), createProfileBox());
        results.getStyleClass().add("primary-background");
        results.setPadding(new Insets(30, 50, 0, 50));
        return results;
    }

    private Node createProfileHeader() {
        Label result = new Label("Volunteer Profile");
        result.getStyleClass().add("label-heading2");
        return result;
    }

    private Node createProfileBox() {
        HBox results = new HBox(30, createProfileImage(), createProfileDetails());
        results.setPadding(new Insets(30));
        results.getStyleClass().add("white-background");
        return results;
    }

    private Node createProfileImage() {
        Image profileImage = new Image(Objects.requireNonNull(getClass().getResource("/images/profile-icon.png")).toString());
        return new ImageView(profileImage);
    }

    private Node createProfileDetails() {
        return GUI.createVBox(30, new Insets(0), Pos.TOP_LEFT,
                GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                        GUI.createLabelRow("Volunteer ID:", String.valueOf(model.getId())),
                        GUI.createBoundLabelRow("First Name:", model.fNameProperty()),
                        GUI.createBoundLabelRow("Last Name:", model.lNameProperty())),
                GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                        GUI.createBoundLabelRow("Email:", model.emailProperty()),
                        GUI.createBoundLabelRow("Phone Number:", model.phoneProperty()),
                        GUI.createBoundLabelRow("Status:", model.statusProperty()),
                        GUI.createLabelRow("Date Joined:", model.getFormattedJoinDate())),
                GUI.createButton("Edit Profile", this::showEditProfileDialog)
        );
    }

    private void showEditProfileDialog() {
        GUI.showDialog("Edit Organization Profile", createEditProfileDialog(), "Save", updateProfile);
    }

    private Region createEditProfileDialog() {
        int width = 265;
        return GUI.createVBox(10, new Insets(30), Pos.CENTER,
                GUI.createInputRow("First Name:", editedModel.fNameProperty(), width),
                GUI.createInputRow("Last Name:", editedModel.lNameProperty(), width),
                GUI.createInputRow("Email:", editedModel.emailProperty(), width),
                GUI.createInputRow("Phone Number:", editedModel.phoneProperty(), width),
                GUI.createInputRow("Status:", editedModel.statusProperty(), width));
    }

}
