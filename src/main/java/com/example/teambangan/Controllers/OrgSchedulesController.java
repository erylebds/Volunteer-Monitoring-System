package com.example.teambangan.Controllers;

import com.example.teambangan.Model.*;
import com.example.teambangan.Views.GUI;
import com.example.teambangan.Views.OrgSchedulesView;
import javafx.scene.layout.Region;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class OrgSchedulesController {

    private final OrgSchedulesModel model;
    private final OrgSchedulesView view;

    public OrgSchedulesController(OrganizationModel orgModel) {
        this.model = new OrgSchedulesModel(orgModel.getOrganization().getId());
        this.view = new OrgSchedulesView(model, this::addSchedule, this::updateSchedule);
    }

    public Region getView() {
        return view.build();
    }

    private void addSchedule() {
        String csName = model.getCsName();
        String location = model.getLocation();
        String maxVolunteersStr = model.getMaxVolunteers();
        LocalDate date = LocalDate.parse(
                model.getMonth()+"-"+model.getDay()+"-"+model.getYear(),
                DateTimeFormatter.ofPattern("MMMM-d-uuuu"));
        CommunityService cs = Data.getService(csName);
        LocalTime startTime = LocalTime.parse(
                model.getStartHours()+"-"+model.getStartMinutes(),
                DateTimeFormatter.ofPattern("HH-mm"));
        LocalTime endTime = LocalTime.parse(
                model.getEndHours()+"-"+model.getEndMinutes(),
                DateTimeFormatter.ofPattern("HH-mm"));

        if (validInputs(cs, csName, location, maxVolunteersStr, date, startTime, endTime)) {
            int maxVolunteers = Integer.parseInt(maxVolunteersStr);
            Data.addSchedule(cs.getServiceID(), date, startTime, endTime, location, maxVolunteers);
            model.updateSchedules();
            GUI.showInfo("Your schedule has been added.");
        }
    }

    private void updateSchedule() {
        String csName = model.getCsName();
        String location = model.getLocation();
        String maxVolunteersStr = model.getMaxVolunteers();
        LocalDate date = LocalDate.parse(
                model.getMonth()+"-"+model.getDay()+"-"+model.getYear(),
                DateTimeFormatter.ofPattern("MMMM-d-uuuu"));
        CommunityService cs = Data.getService(csName);
        LocalTime startTime = LocalTime.parse(
                model.getStartHours()+"-"+model.getStartMinutes(),
                DateTimeFormatter.ofPattern("HH-mm"));
        LocalTime endTime = LocalTime.parse(
                model.getEndHours()+"-"+model.getEndMinutes(),
                DateTimeFormatter.ofPattern("HH-mm"));

        if (validInputs(cs, csName, location, maxVolunteersStr, date, startTime, endTime)) {
            int maxVolunteers = Integer.parseInt(maxVolunteersStr);
            Schedule oldSchedule = model.getSelectedSchedule();
            if (oldSchedule.getServiceName().equals(csName)
                    && oldSchedule.getDate().equals(date)
                    && oldSchedule.getStartTime().equals(startTime)
                    && oldSchedule.getEndTime().equals(endTime)
                    && oldSchedule.getLocation().equals(location)
                    && oldSchedule.getMaxVolunteers() == maxVolunteers) {
                GUI.showInfo("No changes were made.");
                return;
            }

            Data.editSchedule(oldSchedule.getScheduleID(), date, startTime, endTime, location, maxVolunteers);
            Schedule newSchedule = new Schedule(oldSchedule.getScheduleID(), cs.getServiceID(), csName, date, startTime, endTime, location, maxVolunteers);
            model.updateSchedule(oldSchedule.getScheduleID(), newSchedule);
            model.setSelectedSchedule(newSchedule);
            GUI.showInfo("Successfully saved changes.");
        }
    }

    private boolean validInputs(CommunityService cs, String csName, String location, String maxVolunteersStr, LocalDate date, LocalTime startTime, LocalTime endTime) {
        if (csName.isEmpty() || location.isEmpty() || maxVolunteersStr.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return false;
        }

        int maxVolunteers;
        try {
            maxVolunteers = Integer.parseInt(maxVolunteersStr);
        } catch (NumberFormatException e) {
            GUI.showError("The max volunteers field must be an integer.");
            return false;
        }

        if (maxVolunteers < 1) {
            GUI.showError("The value for max volunteers should be a positive number.");
            return false;
        }

        if (cs == null) {
            GUI.showError("The service '"+csName+"' does not exist.");
            return false;
        }

        LocalDate dateNow = LocalDate.now();
        if (date.isBefore(dateNow) || date.equals(dateNow)) {
            GUI.showError("The schedule must be at a later date.");
            return false;
        }

        if (startTime.equals(endTime) || startTime.isAfter(endTime)) {
            GUI.showError("Invalid time.");
            return false;
        }

        return true;
    }

}
