package com.example.teambangan.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class OrganizationModel {

    // organization login tab
    private final StringProperty loginOrgName = new SimpleStringProperty("");
    private final StringProperty loginPassword = new SimpleStringProperty("");

    // organization registration tab
    private final StringProperty registerOrgName = new SimpleStringProperty("");
    private final StringProperty registerPhoneNum = new SimpleStringProperty("");
    private final StringProperty registerAddress = new SimpleStringProperty("");
    private final StringProperty registerPassword = new SimpleStringProperty("");
    private final StringProperty registerWebsite = new SimpleStringProperty("");
    private final StringProperty registerMission = new SimpleStringProperty("");

    private Organization organization;

    public boolean login() {
        String orgName = getLoginOrgName();
        String password = getLoginPassword();
        Organization organization = Data.getOrganization(orgName, password);
        if (organization != null) {
            this.organization = organization;
            return true;
        }
        return false;
    }

    public boolean register() {
        String orgName = getRegisterOrgName();
        Organization organization = Data.getOrganization(orgName);
        if (organization == null) {
            Data.addOrganization(
                    orgName,
                    getRegisterPhoneNum(),
                    getRegisterAddress(),
                    getRegisterPassword(),
                    getRegisterWebsite(),
                    getRegisterMission()
            );
            organization = Data.getOrganization(orgName);
            this.organization = organization;
            return true;
        }
        return false;
    }

    public void clearLoginFields() {
        loginOrgName.set("");
        loginPassword.set("");
    }

    public void clearRegisterFields() {
        registerOrgName.set("");
        registerPhoneNum.set("");
        registerAddress.set("");
        registerPassword.set("");
        registerWebsite.set("");
        registerMission.set("");
    }

    public StringProperty loginOrgNameProperty() {
        return loginOrgName;
    }

    public String getLoginOrgName() {
        return loginOrgName.get();
    }

    public StringProperty registerPhoneNumProperty() {
        return registerPhoneNum;
    }

    public String getRegisterPhoneNum() {
        return registerPhoneNum.get();
    }

    public StringProperty registerAddressProperty() {
        return registerAddress;
    }

    public String getRegisterAddress() {
        return registerAddress.get();
    }

    public StringProperty loginPasswordProperty() {
        return loginPassword;
    }

    public String getLoginPassword() {
        return loginPassword.get();
    }

    public StringProperty registerOrgNameProperty() {
        return registerOrgName;
    }

    public String getRegisterOrgName() {
        return registerOrgName.get();
    }

    public StringProperty registerPasswordProperty() {
        return registerPassword;
    }

    public String getRegisterPassword() {
        return registerPassword.get();
    }

    public StringProperty registerWebsiteProperty() {
        return registerWebsite;
    }

    public String getRegisterWebsite() {
        return registerWebsite.get();
    }

    public StringProperty registerMissionProperty() {
        return registerMission;
    }

    public String getRegisterMission() {
        return registerMission.get();
    }

    public Organization getOrganization() {
        return organization;
    }

}
