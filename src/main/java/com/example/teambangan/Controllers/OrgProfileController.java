package com.example.teambangan.Controllers;

import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.Organization;
import com.example.teambangan.Views.GUI;
import com.example.teambangan.Views.OrgProfileView;
import javafx.scene.layout.Region;

public class OrgProfileController {

    private final Organization model;
    private final Organization editedModel;
    private final OrgProfileView view;

    public OrgProfileController(Organization model) {
        this.model = model;
        this.editedModel = new Organization(model);
        this.view = new OrgProfileView(model, editedModel, this::updateOrgProfile);
    }

    public Region getView() {
        return view.build();
    }

    private void updateOrgProfile() {
        String newOrgName = editedModel.getOrgName();
        String newPhoneNum = editedModel.getPhoneNum();
        String newAddress = editedModel.getAddress();
        String newWebsite = editedModel.getWebsite();
        String newMission = editedModel.getMission();

        if (newOrgName.isEmpty()
                || newPhoneNum.isEmpty()
                || newAddress.isEmpty()
                || newWebsite.isEmpty()
                || newMission.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }

        if (newOrgName.equals(model.getOrgName())
                && newPhoneNum.equals(model.getPhoneNum())
                && newAddress.equals(model.getAddress())
                && newWebsite.equals(model.getWebsite())
                && newMission.equals(model.getMission())) {
            GUI.showInfo("No changes were made.");
            return;
        }

        if (!newOrgName.equals(model.getOrgName()) && Data.getOrganization(newOrgName) != null) {
            GUI.showError("The name " + newOrgName + " is taken.");
            return;
        }

        Data.editOrganization(model.getId(), newOrgName, newPhoneNum, newAddress, newWebsite, newMission);
        updateOrgModel(newOrgName, newPhoneNum, newAddress, newWebsite, newMission);
        GUI.showInfo("Successfully saved changes.");
    }

    private void updateOrgModel(String orgName, String phoneNum, String address, String website, String mission) {
        model.setOrgName(orgName);
        model.setPhoneNum(phoneNum);
        model.setAddress(address);
        model.setWebsite(website);
        model.setMission(mission);
    }

}
