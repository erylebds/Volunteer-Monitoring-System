package com.example.teambangan.Views;

import com.example.teambangan.Controllers.OrgProfileController;
import com.example.teambangan.Controllers.OrgSchedulesController;
import com.example.teambangan.Controllers.ServicesController;
import com.example.teambangan.Model.OrganizationModel;
import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;

import java.util.ArrayList;
import java.util.List;

public class OrganizationView implements Builder<Region> {

    private final OrganizationModel model;
    private final Runnable logout;

    public OrganizationView(OrganizationModel model, Runnable logout) {
        this.model = model;
        this.logout = logout;
    }

    @Override
    public Region build() {
        BorderPane results = new BorderPane();
        results.setTop(createHeader());
        results.setLeft(createNavPanel(results));
        results.setCenter(createDashboard());
        return results;
    }

    private Node createHeader() {
        return GUI.createHeader(
                GUI.createMainHeading("Organization: ", model.getOrganization().orgNameProperty()),
                GUI.createButton("Logout", logout, "secondary-button"));
    }

    private Region createNavPanel(BorderPane borderPane) {
        List<BooleanProperty> tabProperties = new ArrayList<>();
        return GUI.createNavPanel(
                GUI.createNavButton("Dashboard", tabProperties,
                        () -> borderPane.setCenter(createDashboard()), true),
                GUI.createNavButton("Volunteers", tabProperties,
                        () -> borderPane.setCenter(volunteers()), false),
                GUI.createNavButton("Volunteer Logs", tabProperties,
                        () -> borderPane.setCenter(volunteerLogs()), false),
                GUI.createNavButton("Organization Profile", tabProperties,
                        () -> borderPane.setCenter(createOrgProfileView()), false));
    }

    private Node createDashboard() {
        return GUI.createCenterPane(
                new ServicesController(model).getView(),
                new OrgSchedulesController(model).getView());
    }

    private Node volunteers() {
        // placeholder
        return new Label("Volunteers");
    }

    private Node volunteerLogs() {
        // placeholder
        return new Label("Volunteer Logs");
    }

    private Node createOrgProfileView() {
        return new OrgProfileController(model.getOrganization()).getView();
    }

}
