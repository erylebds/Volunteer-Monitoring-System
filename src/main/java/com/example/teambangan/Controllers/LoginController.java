package com.example.teambangan.Controllers;

import com.example.teambangan.Model.OrganizationModel;
import com.example.teambangan.Model.VolunteerModel;
import com.example.teambangan.Views.GUI;
import com.example.teambangan.Views.LoginView;
import javafx.scene.layout.Region;

public class LoginController {

    private final VolunteerModel vModel;
    private final OrganizationModel oModel;
    private final Runnable toVolunteer;
    private final Runnable toOrganization;
    private final LoginView view;

    public LoginController(VolunteerModel vModel, OrganizationModel oModel, Runnable toVolunteer, Runnable toOrganization) {
        this.vModel = vModel;
        this.oModel = oModel;
        this.toVolunteer = toVolunteer;
        this.toOrganization = toOrganization;
        this.view = new LoginView(vModel, oModel, this::vLogin, this::vRegister, this::oLogin, this::oRegister);
    }

    public Region getView() {
        return view.build();
    }

    private void vLogin() {
        if (vModel.getLoginEmail().isEmpty() || vModel.getLoginPassword().isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        if (vModel.login()) {
            toVolunteer.run();
            vModel.clearLoginFields();
        } else {
            GUI.showError("Invalid email or password.");
        }
    }

    private void vRegister() {
        if (vModel.getRegisterFName().isEmpty()
                || vModel.getRegisterLName().isEmpty()
                || vModel.getRegisterEmail().isEmpty()
                || vModel.getRegisterPassword().isEmpty()
                || vModel.getRegisterPhoneNum().isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        if (vModel.getRegisterPassword().length() < 8) {
            GUI.showError("Passwords must be at least 8 characters long");
        }
        if (vModel.register()) {
            toVolunteer.run();
            vModel.clearRegisterFields();
        } else {
            GUI.showError("Account already exists.");
        }
    }

    private void oLogin() {
        if (oModel.getLoginOrgName().isEmpty() || oModel.getLoginPassword().isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        if (oModel.login()) {
            toOrganization.run();
            oModel.clearLoginFields();
        } else {
            GUI.showError("Invalid organization name or password.");
        }
    }

    private void oRegister() {
        if (oModel.getRegisterOrgName().isEmpty()
                || oModel.getRegisterPhoneNum().isEmpty()
                || oModel.getRegisterAddress().isEmpty()
                || oModel.getRegisterPassword().isEmpty()
                || oModel.getRegisterWebsite().isEmpty()
                || oModel.getRegisterMission().isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }
        if (oModel.getRegisterPassword().length() < 8) {
            GUI.showError("Passwords must be at least 8 characters long");
        }
        if (oModel.register()) {
            toOrganization.run();
            oModel.clearRegisterFields();
        } else {
            GUI.showError("Account already exists.");
        }
    }

}
