package com.example.teambangan.Model;

public class CommunityService {
    private final int serviceID;
    private final int orgID;
    private final String name;
    private final String type;
    private final String description;
    private final String category;

    public CommunityService(int serviceID, int orgID, String name, String type, String description, String category) {
        this.serviceID = serviceID;
        this.orgID = orgID;
        this.name = name;
        this.type = type;
        this.description = description;
        this.category = category;
    }

    public int getServiceID() {
        return serviceID;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

}
