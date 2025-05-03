package com.example.teambangan.Controllers;

import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.Volunteer;
import com.example.teambangan.Views.GUI;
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
        String newFName = editedModel.getfName();
        String newLName = editedModel.getlName();
        String newEmail = editedModel.getEmail();
        String newPhone = editedModel.getPhone();
        String newStatus = editedModel.getStatus();

        if (newFName.isEmpty()
                || newLName.isEmpty()
                || newEmail.isEmpty()
                || newPhone.isEmpty()
                || newStatus.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }

        if (newFName.equals(model.getfName())
                && newLName.equals(model.getlName())
                && newEmail.equals(model.getEmail())
                && newPhone.equals(model.getPhone())
                && newStatus.equals(model.getStatus())) {
            GUI.showInfo("No changes were made.");
            return;
        }

        if (!newEmail.equals(model.getEmail()) && Data.getVolunteer(newEmail) != null) {
            GUI.showError("The email address " + newEmail + " is taken.");
            return;
        }

        Data.editVolunteer(model.getId(), newFName, newLName, newEmail, newPhone, newStatus);
        updateModel(newFName, newLName, newEmail, newPhone, newStatus);
        GUI.showInfo("Successfully saved changes.");
    }

    private void updateModel(String fName, String lName, String email, String phone, String status) {
        model.setfName(fName);
        model.setlName(lName);
        model.setEmail(email);
        model.setPhone(phone);
        model.setStatus(status);
    }

}
