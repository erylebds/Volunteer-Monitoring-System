package com.example.teambangan.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class VolSchedulesModel {

    private Schedule selectedSchedule;
    private final int volID;
    private final ObservableList<Schedule> schedules;

    public VolSchedulesModel(int volID) {
        this.volID = volID;
        schedules = FXCollections.observableArrayList(Data.getSchedules(volID));
    }

    public int getVolID() {
        return volID;
    }

    public Schedule getSelectedSchedule() {
        return selectedSchedule;
    }

    public void setSelectedSchedule(Schedule selectedSchedule) {
        this.selectedSchedule = selectedSchedule;
    }
}
