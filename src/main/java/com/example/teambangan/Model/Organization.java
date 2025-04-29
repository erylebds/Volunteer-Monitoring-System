package com.example.teambangan.Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Organization {

    private final IntegerProperty id = new SimpleIntegerProperty(0);
    private final StringProperty orgName = new SimpleStringProperty("");
    private final StringProperty phoneNum = new SimpleStringProperty("");
    private final StringProperty address = new SimpleStringProperty("");
    private final StringProperty password = new SimpleStringProperty("");
    private final StringProperty website = new SimpleStringProperty("");
    private final StringProperty mission = new SimpleStringProperty("");

    public Organization(int id, String orgName, String phoneNum, String address, String password, String website, String mission) {
        this.id.set(id);
        this.orgName.set(orgName);
        this.phoneNum.set(phoneNum);
        this.address.set(address);
        this.password.set(password);
        this.website.set(website);
        this.mission.set(mission);
    }

    public Organization(Organization org) {
        this.id.set(org.getID());
        this.orgName.set(org.getOrgName());
        this.phoneNum.set(org.getPhoneNum());
        this.address.set(org.getAddress());
        this.website.set(org.getWebsite());
        this.mission.set(org.getMission());
    }

    public int getID() {
        return id.get();
    }

    public String getOrgName() {
        return orgName.get();
    }

    public String getPhoneNum() {
        return phoneNum.get();
    }

    public String getAddress() {
        return address.get();
    }

    public String getPassword() {
        return password.get();
    }

    public String getWebsite() {
        return website.get();
    }

    public String getMission() {
        return mission.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public void setOrgName(String orgName) {
        this.orgName.set(orgName);
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum.set(phoneNum);
    }

    public void setAddress(String address) {
        this.address.set(address);
    }

    public void setWebsite(String website) {
        this.website.set(website);
    }

    public void setMission(String mission) {
        this.mission.set(mission);
    }

    public StringProperty orgNameProperty() {
        return orgName;
    }

    public StringProperty phoneNumProperty() {
        return phoneNum;
    }

    public StringProperty addressProperty() {
        return address;
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public StringProperty websiteProperty() {
        return website;
    }

    public StringProperty missionProperty() {
        return mission;
    }

}
