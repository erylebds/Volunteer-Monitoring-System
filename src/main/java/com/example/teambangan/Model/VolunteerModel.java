package com.example.teambangan.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class VolunteerModel {

    // volunteer login tab
    private final StringProperty loginEmail = new SimpleStringProperty("");
    private final StringProperty loginPassword = new SimpleStringProperty("");

    // volunteer registration tab
    private final StringProperty registerFName = new SimpleStringProperty("");
    private final StringProperty registerLName = new SimpleStringProperty("");
    private final StringProperty registerEmail = new SimpleStringProperty("");
    private final StringProperty registerPassword = new SimpleStringProperty("");
    private final StringProperty registerPhoneNum = new SimpleStringProperty("");

    private Volunteer volunteer;

    public boolean login() {
        String email = getLoginEmail();
        String password = getLoginPassword();
        Volunteer volunteer = Data.getVolunteer(email, password);
        if (volunteer != null && password.equals(volunteer.getPassword())) {
            this.volunteer = volunteer;
            return true;
        }
        return false;
    }

    public boolean register() {
        String email = getRegisterEmail();
        Volunteer volunteer = Data.getVolunteer(email);
        if (volunteer == null) {
            Data.addVolunteer(
                    getRegisterFName(),
                    getRegisterLName(),
                    email,
                    getRegisterPassword(),
                    getRegisterPhoneNum()
            );
            this.volunteer = Data.getVolunteer(email);
            return true;
        }
        return false;
    }

    public void clearLoginFields() {
        loginEmail.set("");
        loginPassword.set("");
    }

    public void clearRegisterFields() {
        registerFName.set("");
        registerLName.set("");
        registerEmail.set("");
        registerPassword.set("");
        registerPhoneNum.set("");
    }

    public String getLoginEmail() {
        return loginEmail.get();
    }

    public StringProperty loginEmailProperty() {
        return loginEmail;
    }

    public String getLoginPassword() {
        return loginPassword.get();
    }

    public StringProperty loginPasswordProperty() {
        return loginPassword;
    }

    public StringProperty registerFNameProperty() {
        return registerFName;
    }

    public String getRegisterFName() {
        return registerFName.get();
    }

    public StringProperty registerLNameProperty() {
        return registerLName;
    }

    public String getRegisterLName() {
        return registerLName.get();
    }

    public StringProperty registerEmailProperty() {
        return registerEmail;
    }

    public String getRegisterEmail() {
        return registerEmail.get();
    }

    public StringProperty registerPasswordProperty() {
        return registerPassword;
    }

    public String getRegisterPassword() {
        return registerPassword.get();
    }

    public StringProperty registerPhoneNumProperty() {
        return registerPhoneNum;
    }

    public String getRegisterPhoneNum() {
        return registerPhoneNum.get();
    }

    public Volunteer getVolunteer() {
        return volunteer;
    }

}
