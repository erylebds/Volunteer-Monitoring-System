package com.example.teambangan.Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class OrgSchedulesModel {

    private Schedule selectedSchedule;
    private final int orgID;
    private final ObservableList<Schedule> schedules;
    private final ObservableList<String> months;
    private final ObservableList<Integer> days;
    private final ObservableList<Integer> years;

    // dialog box
    private final StringProperty csName = new SimpleStringProperty("");
    private final StringProperty month = new SimpleStringProperty("January");
    private final IntegerProperty day = new SimpleIntegerProperty(1);
    private final IntegerProperty year = new SimpleIntegerProperty(LocalDate.now().getYear());
    private final StringProperty startHours = new SimpleStringProperty("00");
    private final StringProperty startMinutes = new SimpleStringProperty("00");
    private final StringProperty endHours = new SimpleStringProperty("00");
    private final StringProperty endMinutes = new SimpleStringProperty("00");
    private final StringProperty location = new SimpleStringProperty("");
    private final StringProperty maxVolunteers = new SimpleStringProperty("");

    public OrgSchedulesModel(int orgID) {
        this.orgID = orgID;
        schedules = FXCollections.observableArrayList(Data.getSchedules(orgID));
        months = FXCollections.observableArrayList();
        months.addAll("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December");
        days = FXCollections.observableArrayList();
        setDays(0);
        years = FXCollections.observableArrayList();
        setYears();
        month.addListener((observableValue, oldValue, newValue) -> setDays(days.get(days.size() - 1)));
    }

    public ObservableList<String> getMonths() {
        return months;
    }

    public ObservableList<String> getHours() {
        List<String> hours = new ArrayList<>();
        for (int hour = 0; hour <= 23; hour++) {
            hours.add(String.format("%02d", hour));
        }
        return FXCollections.observableArrayList(hours);
    }

    public ObservableList<String> getMinutes() {
        List<String> minutes = new ArrayList<>();
        for (int minute = 0; minute <= 60; minute++) {
            minutes.add(String.format("%02d", minute));
        }
        return FXCollections.observableArrayList(minutes);
    }

    private void setDays(int prevTotal) {
        int currTotal = getTotalDays(month.get());
        if (prevTotal < currTotal) {
            for (int day = prevTotal + 1; day <= currTotal; day++) {
                days.add(day);
            }
        } else if (prevTotal > currTotal) {
            days.subList(currTotal, prevTotal).clear();
        }
    }

    private int getTotalDays(String month) {
        int total;
        switch (month) {
            case "April":
            case "June":
            case "September":
            case "November": total = 30;
                break;
            case "February": total = 28;
                break;
            default: total = 31;
        }
        return total;
    }

    public void setSelectedSchedule(Schedule selectedSchedule) {
        this.selectedSchedule = selectedSchedule;
        LocalDate date = selectedSchedule.getDate();
        LocalTime startTime = selectedSchedule.getStartTime();
        LocalTime endTime = selectedSchedule.getEndTime();

        csName.set(selectedSchedule.getServiceName());
        month.set(toTitleCase(date.getMonth().toString()));
        day.set(date.getDayOfMonth());
        year.set(date.getYear());
        startHours.set(String.format("%02d", startTime.getHour()));
        startMinutes.set(String.format("%02d", startTime.getMinute()));
        endHours.set(String.format("%02d", endTime.getHour()));
        endMinutes.set(String.format("%02d", endTime.getMinute()));
        location.set(selectedSchedule.getLocation());
        maxVolunteers.set(selectedSchedule.getMaxVolunteers()+"");
    }

    private String toTitleCase(String str) {
        str = str.toLowerCase();
        char[] chars = str.toCharArray();
        chars[0] = (chars[0]+"").toUpperCase().charAt(0);
        return String.valueOf(chars);
    }

    public void reset() {
        csName.set("");
        month.set("January");
        day.set(1);
        year.set(LocalDate.now().getYear());
        startHours.set("00");
        startMinutes.set("00");
        endHours.set("00");
        endMinutes.set("00");
        location.set("");
        maxVolunteers.set("");
    }

    public Schedule getSelectedSchedule() {
        return selectedSchedule;
    }

    public ObservableList<Integer> getDays() {
        return days;
    }

    private void setYears() {
        int yearNow = LocalDate.now().getYear();
        for (int year = yearNow; year <= yearNow + 10; year++) {
            years.add(year);
        }
    }

    public ObservableList<Integer> getYears() {
        return years;
    }

    public ObservableList<Schedule> getSchedules() {
        return schedules;
    }

    public void updateSchedules() {
        schedules.setAll(Data.getSchedules(orgID));
    }

    public StringProperty csNameProperty() {
        return csName;
    }

    public String getCsName() {
        return csName.get();
    }

    public StringProperty monthProperty() {
        return month;
    }

    public String getMonth() {
        return month.get();
    }

    public IntegerProperty dayProperty() {
        return day;
    }

    public int getDay() {
        return day.get();
    }

    public IntegerProperty yearProperty() {
        return year;
    }

    public int getYear() {
        return year.get();
    }

    public StringProperty startHoursProperty() {
        return startHours;
    }

    public String getStartHours() {
        return startHours.get();
    }

    public StringProperty startMinutesProperty() {
        return startMinutes;
    }

    public String getStartMinutes() {
        return startMinutes.get();
    }

    public StringProperty endHoursProperty() {
        return endHours;
    }

    public String getEndHours() {
        return endHours.get();
    }

    public StringProperty endMinutesProperty() {
        return endMinutes;
    }

    public String getEndMinutes() {
        return endMinutes.get();
    }

    public StringProperty locationProperty() {
        return location;
    }

    public String getLocation() {
        return location.get();
    }

    public StringProperty maxVolunteersProperty() {
        return maxVolunteers;
    }

    public String getMaxVolunteers() {
        return maxVolunteers.get();
    }

    public void updateSchedule(int scheduleID, Schedule newSchedule) {
        for (int i = 0; i < schedules.size(); i++) {
            if (schedules.get(i).getScheduleID() == scheduleID) {
                schedules.set(i, newSchedule);
                return;
            }
        }
    }

}
