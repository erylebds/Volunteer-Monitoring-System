package com.example.teambangan.Controllers;

import com.example.teambangan.Model.CommunityService;
import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.OrganizationModel;
import com.example.teambangan.Model.ServicesModel;
import com.example.teambangan.Views.GUI;
import com.example.teambangan.Views.ServicesView;
import javafx.scene.layout.Region;

public class ServicesController {

    private final ServicesModel model;
    private final ServicesView view;

    public ServicesController(OrganizationModel orgModel) {
        this.model = new ServicesModel(orgModel.getOrganization().getId());
        this.view = new ServicesView(model, this::addService, this::editService);
    }

    public Region getView() {
        return view.build();
    }

    private void addService() {
        String name = model.getName();
        String type = model.getType();
        String description = model.getDescription();
        String category = model.getCategory();
        if (name.isEmpty()
                || type.isEmpty()
                || description.isEmpty()
                || category.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        if (Data.getService(name) != null) {
            GUI.showError("The community service already exists.");
            return;
        }
        Data.addService(model.getOrgID(), name, type, description, category);
        model.addService(Data.getService(name));
        model.clearFields();
        GUI.showInfo("Your community service has been added.");
    }

    private void editService() {
        String name = model.getName();
        String type = model.getType();
        String description = model.getDescription();
        String category = model.getCategory();
        if (name.isEmpty()
                || type.isEmpty()
                || description.isEmpty()
                || category.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        CommunityService cs = model.getSelectedService();
        if (cs.getName().equals(name)
                && cs.getType().equals(type)
                && cs.getDescription().equals(description)
                && cs.getCategory().equals(category)) {
            GUI.showInfo("No changes have been made.");
            return;
        }
        Data.editService(cs.getServiceID(), name, type, description, category);
        cs = Data.getService(name);
        model.updateService(cs.getServiceID(), cs);
        model.setSelectedService(cs);
        GUI.showInfo("Successfully saved changes.");
    }

}
