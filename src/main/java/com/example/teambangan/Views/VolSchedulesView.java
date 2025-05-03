package com.example.teambangan.Views;

import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.Schedule;
import com.example.teambangan.Model.VolSchedulesModel;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;
import javafx.util.Builder;

public class VolSchedulesView implements Builder<Region> {

    private final VolSchedulesModel model;
    private final Runnable register;
    private TableView<Schedule> table;

    public VolSchedulesView(VolSchedulesModel model, Runnable register) {
        this.model = model;
        this.register = register;
    }

    @Override
    public Region build() {
        table = createScheduleTable();
        return GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                GUI.createSubHeading("Schedules"),
                table,
                createRegisterButton());
    }

    private TableView<Schedule> createScheduleTable() {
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

        results.setItems(FXCollections.observableArrayList(Data.getAvailableSchedules(model.getVolID())));
        results.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return results;
    }

    private Node createRegisterButton() {
        Button result = new Button("Register");
        result.setOnAction(e -> attemptRegistration());
        return result;
    }

    private void attemptRegistration() {
        Schedule selectedSchedule = table.getSelectionModel().getSelectedItem();
        if (selectedSchedule == null) {
            GUI.showError("No selected schedule row.");
        } else {
            model.setSelectedSchedule(selectedSchedule);
            register.run();
        }
    }

}
