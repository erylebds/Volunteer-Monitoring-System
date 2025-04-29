package com.example.teambangan.Controllers;

import com.example.teambangan.Model.OrganizationModel;
import com.example.teambangan.Views.OrganizationView;
import javafx.scene.layout.Region;

public class OrganizationController {

    private final OrganizationView view;

    public OrganizationController(OrganizationModel model, Runnable toLogin) {
        view = new OrganizationView(model, toLogin);
    }

    public Region getView() {
        return view.build();
    }

}
