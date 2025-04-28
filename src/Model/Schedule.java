package Model;

import java.sql.Date;

public class Schedule {
    int scheduleID, serviceID, maxVolunteers;
    String startTime, endTime, location;
    Date date;

    public Schedule(int scheduleID, int serviceID, int maxVolunteers, String startTime,
                    String endTime, String location, Date date) {
        this.scheduleID = scheduleID;
        this.serviceID = serviceID;
        this.maxVolunteers = maxVolunteers;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.date = date;
    }

    public int getScheduleID() {
        return scheduleID;
    }

    public int getServiceID() {
        return serviceID;
    }

    public int getMaxVolunteers() {
        return maxVolunteers;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getLocation() {
        return location;
    }
}
