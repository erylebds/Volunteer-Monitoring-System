package com.example.teambangan.Controllers;

import com.example.teambangan.Model.Data;
import com.example.teambangan.Model.Organization;
import com.example.teambangan.Views.GUI;
import com.example.teambangan.Views.OrgProfileView;
import javafx.scene.layout.Region;

public class OrgProfileController {

    private final Organization orgModel;
    private final Organization editedOrgModel;
    private final OrgProfileView view;

    public OrgProfileController(Organization orgModel) {
        this.orgModel = orgModel;
        this.editedOrgModel = new Organization(orgModel);
        this.view = new OrgProfileView(orgModel, editedOrgModel, this::updateOrgProfile);
    }

    public Region getView() {
        return view.build();
    }

    private void updateOrgProfile() {
        String newOrgName = editedOrgModel.getOrgName();
        String newPhoneNum = editedOrgModel.getPhoneNum();
        String newAddress = editedOrgModel.getAddress();
        String newWebsite = editedOrgModel.getWebsite();
        String newMission = editedOrgModel.getMission();

        if (newOrgName.isEmpty()
                || newPhoneNum.isEmpty()
                || newAddress.isEmpty()
                || newWebsite.isEmpty()
                || newMission.isEmpty()) {
            GUI.showError("All fields must be filled in.");
            return;
        }

        if (newOrgName.equals(orgModel.getOrgName())
                && newPhoneNum.equals(orgModel.getPhoneNum())
                && newAddress.equals(orgModel.getAddress())
                && newWebsite.equals(orgModel.getWebsite())
                && newMission.equals(orgModel.getMission())) {
            GUI.showInfo("No changes were made.");
            return;
        }

        if (!newOrgName.equals(orgModel.getOrgName()) && Data.getOrganization(newOrgName) != null) {
            GUI.showError("The name " + newOrgName + " is taken.");
            return;
        }

        Data.editOrganization(orgModel.getID(), newOrgName, newPhoneNum, newAddress, newWebsite, newMission);
        updateOrgModel(newOrgName, newPhoneNum, newAddress, newWebsite, newMission);
        GUI.showInfo("Successfully saved changes.");
    }

    private void updateOrgModel(String orgName, String phoneNum, String address, String website, String mission) {
        orgModel.setOrgName(orgName);
        orgModel.setPhoneNum(phoneNum);
        orgModel.setAddress(address);
        orgModel.setWebsite(website);
        orgModel.setMission(mission);
    }

}
