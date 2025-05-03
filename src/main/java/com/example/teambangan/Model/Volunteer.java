package com.example.teambangan.Model;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Volunteer {
    private final IntegerProperty id = new SimpleIntegerProperty(0);
    private final StringProperty fName = new SimpleStringProperty("");
    private final StringProperty lName = new SimpleStringProperty("");
    private final StringProperty email = new SimpleStringProperty("");
    private final StringProperty password = new SimpleStringProperty("");
    private final StringProperty phone = new SimpleStringProperty("");
    private final StringProperty status = new SimpleStringProperty("");
    private final ObjectProperty<LocalDate> joinDate = new SimpleObjectProperty<>();

    public Volunteer(int id, String fName, String lName, String email, String password, String phone, String status, LocalDate joinDate) {
        this.id.set(id);
        this.fName.set(fName);
        this.lName.set(lName);
        this.email.set(email);
        this.password.set(password);
        this.phone.set(phone);
        this.status.set(status);
        this.joinDate.set(joinDate);
    }

    public Volunteer(Volunteer volunteer) {
        this.id.set(volunteer.getId());
        this.fName.set(volunteer.getfName());
        this.lName.set(volunteer.getlName());
        this.email.set(volunteer.getEmail());
        this.password.set(volunteer.getPassword());
        this.phone.set(volunteer.getPhone());
        this.status.set(volunteer.getStatus());
        this.joinDate.set(volunteer.getJoinDate());
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public StringProperty fNameProperty() {
        return fName;
    }

    public StringProperty lNameProperty() {
        return lName;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public StringProperty phoneProperty() {
        return phone;
    }

    public StringProperty statusProperty() {
        return status;
    }

    public ObjectProperty<LocalDate> joinDateProperty() {
        return joinDate;
    }

    public int getId() {
        return id.get();
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public String getfName() {
        return fName.get();
    }

    public void setfName(String fName) {
        this.fName.set(fName);
    }

    public String getlName() {
        return lName.get();
    }

    public void setlName(String lName) {
        this.lName.set(lName);
    }

    public String getEmail() {
        return email.get();
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public String getPassword() {
        return password.get();
    }

    public void setPassword(String password) {
        this.password.set(password);
    }

    public String getPhone() {
        return phone.get();
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public String getStatus() {
        return status.get();
    }

    public void setStatus(String status) {
        this.status.set(status);
    }

    public LocalDate getJoinDate() {
        return joinDate.get();
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate.set(joinDate);
    }

}
