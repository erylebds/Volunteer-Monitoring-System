package com.example.teambangan.Views;

import com.example.teambangan.Model.Organization;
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

public class OrgProfileView implements Builder<Region> {

    private final Organization orgModel;
    private final Organization editedOrgModel;
    private final Runnable updateProfile;

    public OrgProfileView(Organization orgModel, Organization editedOrgModel, Runnable updateProfile) {
        this.orgModel = orgModel;
        this.editedOrgModel = editedOrgModel;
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
        Label result = new Label("Organization Profile");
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
        return GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                GUI.createBoundLabelInt("Organization ID:", orgModel.idProperty()),
                GUI.createBoundLabelRow("Organization Name:", orgModel.orgNameProperty()),
                GUI.createBoundLabelRow("Contact Number:", orgModel.phoneNumProperty()),
                GUI.createBoundLabelRow("Address:", orgModel.addressProperty()),
                GUI.createBoundLabelRow("Website:", orgModel.websiteProperty()),
                GUI.createVBox(5, new Insets(0), Pos.TOP_LEFT,
                        new Label("Mission Statement:"), GUI.createBoundLabel(orgModel.missionProperty())),
                GUI.createButton("Edit Profile", this::showEditProfileDialog)
        );
    }

    private void showEditProfileDialog() {
        GUI.showDialog("Edit Organization Profile", createEditProfileDialog(), "Save", updateProfile);
    }

    private Region createEditProfileDialog() {
        int width = 265;
        return GUI.createVBox(10, new Insets(30), Pos.CENTER,
                GUI.createInputRow("Organization Name:", editedOrgModel.orgNameProperty(), width),
                GUI.createInputRow("Contact Number:", editedOrgModel.phoneNumProperty(), width),
                GUI.createInputRow("Address:", editedOrgModel.addressProperty(), width),
                GUI.createInputRow("Website:", editedOrgModel.websiteProperty(), width),
                GUI.createInputRow("Mission Statement:", editedOrgModel.missionProperty(), width));
    }

}
