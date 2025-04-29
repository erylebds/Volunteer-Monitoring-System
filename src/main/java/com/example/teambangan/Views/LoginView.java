package com.example.teambangan.Views;

import com.example.teambangan.Model.OrganizationModel;
import com.example.teambangan.Model.VolunteerModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;

public class LoginView implements Builder<Region> {

    private final VolunteerModel vModel;
    private final OrganizationModel oModel;
    private final Runnable vLogin;
    private final Runnable vRegister;
    private final Runnable oLogin;
    private final Runnable oRegister;

    public LoginView(VolunteerModel vModel, OrganizationModel oModel, Runnable vLogin, Runnable vRegister, Runnable oLogin, Runnable oRegister) {
        this.vModel = vModel;
        this.oModel = oModel;
        this.vLogin = vLogin;
        this.vRegister = vRegister;
        this.oLogin = oLogin;
        this.oRegister = oRegister;
    }

    @Override
    public Region build() {
        TabPane tabPane = new TabPane();

        Tab vLoginTab = new Tab("Volunteer Login");
        vLoginTab.setContent(createVolunteerLogin());

        Tab vRegisterTab = new Tab("Volunteer Registration");
        vRegisterTab.setContent(createVolunteerRegistration());

        Tab oLoginTab = new Tab("Organization Login");
        oLoginTab.setContent(createOrganizationLogin());

        Tab oRegisterTab = new Tab("Organization Registration");
        oRegisterTab.setContent(createOrganizationRegistration());

        tabPane.getTabs().addAll(vLoginTab, vRegisterTab, oLoginTab, oRegisterTab);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        return tabPane;
    }

    private Region createVolunteerLogin() {
        Insets padding = new Insets(50);
        int width = 265;
        return GUI.createVBox(10, padding, Pos.CENTER,
                GUI.createInputRow("Email:", vModel.loginEmailProperty(), width),
                GUI.createPasswordInputRow(vModel.loginPasswordProperty(), width),
                GUI.createButton("Login", vLogin));
    }

    private Region createVolunteerRegistration() {
        Insets padding = new Insets(50);
        int width = 265;
        return GUI.createVBox(10, padding, Pos.CENTER,
                GUI.createInputRow("First Name:", vModel.registerFNameProperty(), width),
                GUI.createInputRow("Last Name:", vModel.registerLNameProperty(), width),
                GUI.createInputRow("Email:", vModel.registerEmailProperty(), width),
                GUI.createPasswordInputRow(vModel.registerPasswordProperty(), width),
                GUI.createInputRow("Phone Number:", vModel.registerPhoneNumProperty(), width),
                GUI.createButton("Register", vRegister));
    }

    private Region createOrganizationLogin() {
        Insets padding = new Insets(50);
        int width = 265;
        return GUI.createVBox(10, padding, Pos.CENTER,
                GUI.createInputRow("Organization Name:", oModel.loginOrgNameProperty(), width),
                GUI.createPasswordInputRow(oModel.loginPasswordProperty(), width),
                GUI.createButton("Login", oLogin));
    }

    private Region createOrganizationRegistration() {
        Insets padding = new Insets(50);
        int width = 265;
        return GUI.createVBox(10, padding, Pos.CENTER,
                GUI.createInputRow("Organization Name:", oModel.registerOrgNameProperty(), width),
                GUI.createInputRow("Phone Number:", oModel.registerPhoneNumProperty(), width),
                GUI.createInputRow("Address:", oModel.registerAddressProperty(), width),
                GUI.createPasswordInputRow(oModel.registerPasswordProperty(), width),
                GUI.createInputRow("Website:", oModel.registerWebsiteProperty(), width),
                GUI.createInputRow("Mission Statement:", oModel.registerMissionProperty(), width),
                GUI.createButton("Register", oRegister));
    }

}
