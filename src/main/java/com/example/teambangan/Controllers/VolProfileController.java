package com.example.teambangan.Controllers;

import com.example.teambangan.Model.Volunteer;
import com.example.teambangan.Views.VolProfileView;
import javafx.scene.layout.Region;

public class VolProfileController {

    private final Volunteer model;
    private final Volunteer editedModel;
    private final VolProfileView view;

    public VolProfileController(Volunteer model) {
        this.model = model;
        this.editedModel = new Volunteer(model);
        this.view = new VolProfileView(model, editedModel, this::updateProfile);
    }

    public Region getView() {
        return view.build();
    }

    private void updateProfile() {

    }

    private void updateModel() {

    }

}
