package com.example.teambangan.Views;

import com.example.teambangan.Model.Schedule;
import com.example.teambangan.Model.OrgSchedulesModel;
import javafx.beans.property.StringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.util.Builder;

public class OrgSchedulesView implements Builder<Region> {

    private final OrgSchedulesModel model;
    private final Runnable addSchedule;
    private final Runnable updateSchedule;
    private TableView<Schedule> table;

    public OrgSchedulesView(OrgSchedulesModel model, Runnable addSchedule, Runnable updateSchedule) {
        this.model = model;
        this.addSchedule = addSchedule;
        this.updateSchedule = updateSchedule;
    }

    @Override
    public Region build() {
        table = createScheduleTable();
        return GUI.createVBox(10, new Insets(0), Pos.TOP_LEFT,
                GUI.createSubHeading("Available Schedules"),
                table,
                createScheduleButtons());
    }

    private TableView<Schedule> createScheduleTable() {
        table = new TableView<>();

        TableColumn<Schedule, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("formattedDate"));
        table.getColumns().add(dateCol);

        TableColumn<Schedule, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("formattedTime"));
        table.getColumns().add(timeCol);

        TableColumn<Schedule, String> csNameCol = new TableColumn<>("Service");
        csNameCol.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        table.getColumns().add(csNameCol);

        TableColumn<Schedule, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        table.getColumns().add(locationCol);

        TableColumn<Schedule, Integer> maxVolunteersCol = new TableColumn<>("Max Volunteers");
        maxVolunteersCol.setCellValueFactory(new PropertyValueFactory<>("maxVolunteers"));
        table.getColumns().add(maxVolunteersCol);

        table.setItems(model.getSchedules());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return table;
    }

    private Node createScheduleButtons() {
        HBox results = new HBox(10,
                GUI.createButton("Add Schedule", this::showAddScheduleDialog),
                GUI.createButton("Edit Schedule", this::showEditScheduleDialog));
        results.setPadding(new Insets(10, 0, 10, 0));
        return results;
    }

    private void showAddScheduleDialog() {
        model.reset();
        GUI.showDialog("Add Schedule", createScheduleDialog(), "Add", addSchedule);
    }

    private void showEditScheduleDialog() {
        Schedule selectedSchedule = table.getSelectionModel().getSelectedItem();
        if (selectedSchedule == null) {
            GUI.showError("No selected schedule row.");
        } else {
            model.setSelectedSchedule(selectedSchedule);
            GUI.showDialog("Edit Schedule", createScheduleDialog(), "Save", updateSchedule);
        }
    }

    private Region createScheduleDialog() {
        int width = 290;
        return GUI.createVBox(10, new Insets(30), Pos.CENTER,
                GUI.createInputRow("Service Name:", model.csNameProperty(), width),
                GUI.createInputRow("Date:", createDateInput(), width),
                GUI.createInputRow("Start Time:", createStartTimeInput(), width),
                GUI.createInputRow("End Time:", createEndTimeInput(), width),
                GUI.createInputRow("Location:", model.locationProperty(), width),
                GUI.createInputRow("Max Volunteers:", model.maxVolunteersProperty(), width));
    }

    private Node createDateInput() {
        ComboBox<String> months = new ComboBox<>(model.getMonths());
        ComboBox<Integer> days = new ComboBox<>(model.getDays());
        ComboBox<Integer> years = new ComboBox<>(model.getYears());

        months.valueProperty().bindBidirectional(model.monthProperty());
        days.valueProperty().bindBidirectional(model.dayProperty().asObject());
        years.valueProperty().bindBidirectional(model.yearProperty().asObject());

        HBox results = new HBox(months, days, years);
        results.setAlignment(Pos.CENTER);
        return results;
    }

    private Node createStartTimeInput() {
        return createTimeInput(model.startHoursProperty(), model.startMinutesProperty());
    }

    private Node createEndTimeInput() {
        return createTimeInput(model.endHoursProperty(), model.endMinutesProperty());
    }

    private Node createTimeInput(StringProperty hoursProperty, StringProperty minutesProperty) {
        ComboBox<String> hours = new ComboBox<>(model.getHours());
        ComboBox<String> minutes = new ComboBox<>(model.getMinutes());
        hours.valueProperty().bindBidirectional(hoursProperty);
        minutes.valueProperty().bindBidirectional(minutesProperty);
        HBox results = new HBox(hours, new Label(" : "), minutes);
        results.setAlignment(Pos.CENTER);
        return results;
    }
    
}
