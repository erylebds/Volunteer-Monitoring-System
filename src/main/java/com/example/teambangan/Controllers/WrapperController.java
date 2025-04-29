package com.example.teambangan.Controllers;

import com.example.teambangan.Model.OrganizationModel;
import com.example.teambangan.Model.VolunteerModel;
import com.example.teambangan.Views.WrapperView;
import javafx.scene.layout.Region;

public class WrapperController {

    private final VolunteerModel vModel;
    private final OrganizationModel oModel;
    private final WrapperView wrapperView;
    private final Runnable maximize;
    private final Runnable minimize;

    public WrapperController(Runnable maximize, Runnable minimize) {
        this.vModel = new VolunteerModel();
        this.oModel = new OrganizationModel();
        this.wrapperView = new WrapperView();
        this.maximize = maximize;
        this.minimize = minimize;
    }

    public Region getView() {
        wrapperView.setCenter(new LoginController(vModel, oModel, this::toVolunteer, this::toOrganization).getView());
        return wrapperView.build();
    }

    private void toVolunteer() {
        maximize.run();
        wrapperView.setCenter(new VolunteerController(vModel, this::toLogin).getView());
    }

    private void toOrganization() {
        maximize.run();
        wrapperView.setCenter(new OrganizationController(oModel, this::toLogin).getView());
    }

    private void toLogin() {
        wrapperView.setCenter(new LoginController(vModel, oModel, this::toVolunteer, this::toOrganization).getView());
        minimize.run();
    }

}
