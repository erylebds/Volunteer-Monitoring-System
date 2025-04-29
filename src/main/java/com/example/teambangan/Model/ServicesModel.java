package com.example.teambangan.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ServicesModel {

    private CommunityService selectedService;
    private final int orgID;
    private final ObservableList<CommunityService> services;

    // dialog box
    private final StringProperty name = new SimpleStringProperty("");
    private final StringProperty type = new SimpleStringProperty("");
    private final StringProperty description = new SimpleStringProperty("");
    private final StringProperty category = new SimpleStringProperty("");

    public ServicesModel(int orgID) {
        this.orgID = orgID;
        this.services = FXCollections.observableArrayList(Data.getServices(orgID));
    }

    public int getOrgID() {
        return orgID;
    }

    public ObservableList<CommunityService> getServices() {
        return services;
    }

    public void clearFields() {
        name.set("");
        type.set("");
        description.set("");
        category.set("");
    }

    public void setSelectedService(CommunityService cs) {
        this.selectedService = cs;
        name.set(cs.getName());
        type.set(cs.getType());
        description.set(cs.getDescription());
        category.set(cs.getCategory());
    }

    public CommunityService getSelectedService() {
        return selectedService;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty typeProperty() {
        return type;
    }

    public String getType() {
        return type.get();
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    public String getDescription() {
        return description.get();
    }

    public StringProperty categoryProperty() {
        return category;
    }

    public String getCategory() {
        return category.get();
    }

    public void addService(CommunityService service) {
        services.add(service);
    }

    public void updateService(int serviceID, CommunityService service) {
        for (int i = 0; i < services.size(); i++) {
            if (services.get(i).getServiceID() == serviceID) {
                services.set(i, service);
                break;
            }
        }
    }

}
