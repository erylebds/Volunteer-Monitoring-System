package com.example.teambangan.Views;

import com.example.teambangan.Controllers.VolProfileController;
import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.Schedule;
import com.example.teambangan.Model.VolunteerModel;
import javafx.beans.property.BooleanProperty;
import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;

import java.util.ArrayList;
import java.util.List;

public class VolunteerView implements Builder<Region> {

    private final VolunteerModel model;
    private final Runnable logout;

    public VolunteerView(VolunteerModel model, Runnable logout) {
        this.model = model;
        this.logout = logout;
    }

    @Override
    public Region build() {
        BorderPane results = new BorderPane();
        results.setTop(createHeader());
        results.setLeft(createNavPanel(results));
        results.setCenter(GUI.createCenterPane(availableSchedules()));
        return results;
    }

    private Node createHeader() {
        return GUI.createHeader(createUserLabel(), GUI.createButton("Logout", logout, "secondary-button"));
    }

    private Region createNavPanel(BorderPane borderPane) {
        List<BooleanProperty> tabProperties = new ArrayList<>();
        return GUI.createNavPanel(
                GUI.createNavButton("Community Services", tabProperties,
                        () -> borderPane.setCenter(availableSchedules()), true),
                GUI.createNavButton("Participation", tabProperties,
                        () -> borderPane.setCenter(volunteerParticipation()), false),
                GUI.createNavButton("Volunteer Profile", tabProperties,
                        () -> borderPane.setCenter(volunteerProfile()), false));
    }

    private Node createUserLabel() {
        Label results = new Label("Welcome, "+model.getVolunteer().getfName()+" "+model.getVolunteer().getlName());
        results.getStyleClass().add("label-heading1");
        return results;
    }

    private Region availableSchedules() {
        TableView<Schedule> results = new TableView<>();

        TableColumn<Schedule, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("formattedDate"));
        results.getColumns().add(dateCol);

        TableColumn<Schedule, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("formattedTime"));
        results.getColumns().add(timeCol);

        TableColumn<Schedule, String> csNameCol = new TableColumn<>("Service");
        csNameCol.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        results.getColumns().add(csNameCol);

        TableColumn<Schedule, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        results.getColumns().add(locationCol);

        TableColumn<Schedule, Integer> maxVolunteersCol = new TableColumn<>("Max Volunteers");
        maxVolunteersCol.setCellValueFactory(new PropertyValueFactory<>("maxVolunteers"));
        results.getColumns().add(maxVolunteersCol);

        results.setItems(FXCollections.observableArrayList(Data.getAvailableSchedules(model.getVolunteer().getId())));
        results.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return results;
    }

    private Region volunteerParticipation() {
        // placeholder
        return new Label("Volunteer Participation");
    }

    private Region volunteerProfile() {
        return new VolProfileController(model.getVolunteer()).getView();
    }

}
