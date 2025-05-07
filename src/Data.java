
import Model.CommunityService;
import Model.Organization;
import Model.Schedule;
import Model.Volunteer;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class Data {


    private final static Connection con = getConnection();


    private static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/volunteers?user=root&password");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Volunteer getVolunteer(String email, String password) {
        try {
            String query = "SELECT * FROM volunteer WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            return getVolunteer(ps.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Volunteer getVolunteer(String email) {
        try {
            String query = "SELECT * FROM volunteer WHERE email=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            return getVolunteer(ps.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    private static Volunteer getVolunteer(ResultSet rs) throws SQLException {
        Volunteer volunteer = null;
        while (rs.next()) {
            volunteer = new Volunteer(
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getInt(7),
                    rs.getDate(8));
        }
        return volunteer;
    }


    public static void addVolunteer(String fName, String lName, String email, String passwd, String phone) {
        try {
            String query = "INSERT INTO volunteer(first_name, last_name, email, password, phone_number, status, date_joined) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, fName);
            ps.setString(2, lName);
            ps.setString(3, email);
            ps.setString(4, passwd);
            ps.setString(5, phone);
            ps.setString(6, "Active");
            ps.setDate(7, Date.valueOf(LocalDate.now()));
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static List<Schedule> getAvailableSchedules(int volunteerID) {
        try {
            String query = "SELECT schedule_id, service_id, schedule_date, service_name, start_time, end_time, location, max_volunteers, COUNT(case when confirmation_status='confirmed' then confirmation_status end) volunteer_count, COUNT(case when volunteer_id=? then volunteer_id end) matching_volunteer_id FROM community_service NATURAL JOIN schedule NATURAL LEFT JOIN volunteer_participation GROUP BY schedule_id HAVING matching_volunteer_id = 0 AND volunteer_count < max_volunteers AND CURDATE() < schedule_date ORDER BY schedule_date, start_time";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, volunteerID);
            List<Schedule> schedules = new ArrayList<>();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int sID = rs.getInt(1);
                int csID = rs.getInt(2);
                LocalDate date = rs.getDate(3).toLocalDate();
                String csName = rs.getString(4);
                LocalTime start = rs.getTime(5).toLocalTime();
                LocalTime end = rs.getTime(6).toLocalTime();
                String location = rs.getString(7);
                int maxVolunteers = rs.getInt(8);
                schedules.add(new Schedule(sID, csID, csName, date, start, end, location, maxVolunteers));
            }
            return schedules;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Organization getOrganization(String orgName, String password) {
        try {
            String query = "SELECT * FROM organization WHERE org_name=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, orgName);
            ps.setString(2, password);
            return getOrganization(ps.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Organization getOrganization(String orgName) {
        try {
            String query = "SELECT * FROM organization WHERE org_name=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, orgName);
            return getOrganization(ps.executeQuery());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    private static Organization getOrganization(ResultSet rs) throws SQLException {
        Organization organization = null;
        while (rs.next()) {
            organization = new Organization(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7));
        }
        return organization;
    }


    public static void addOrganization(String orgName, String phone, String address, String passwd, String website, String mission) {
        try {
            String query = "INSERT INTO organization(org_name, contact_info, address, password, website, mission_statement) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, orgName);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.setString(4, passwd);
            ps.setString(5, website);
            ps.setString(6, mission);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static List<CommunityService> getServices(int orgID) {
        try {
            String query = "SELECT * FROM community_service WHERE org_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orgID);
            List<CommunityService> services = new ArrayList<>();
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                services.add(new CommunityService(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                ));
            }
            return services;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static CommunityService getService(String name) {
        try {
            String query = "SELECT * FROM community_service WHERE service_name=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            CommunityService cs = null;
            while (rs.next()) {
                cs = new CommunityService(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                );
            }
            return cs;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void addService(int orgID, String name, String type, String desc, String category) {
        try {
            String query = "INSERT INTO community_service(org_id, service_name, service_type, description, category) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orgID);
            ps.setString(2, name);
            ps.setString(3, type);
            ps.setString(4, desc);
            ps.setString(5, category);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void editService(int serviceID, String newName, String newType, String newDesc, String newCategory) {
        try {
            String query = "UPDATE community_service SET service_name=?, service_type=?, description=?, category=? WHERE service_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, newName);
            ps.setString(2, newType);
            ps.setString(3, newDesc);
            ps.setString(4, newCategory);
            ps.setInt(5, serviceID);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static List<Schedule> getSchedules(int orgID) {
        try {
            String query = "SELECT schedule_id, service_id, service_name, schedule_date, start_time, end_time, location, max_volunteers FROM community_service NATURAL JOIN schedule WHERE org_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orgID);
            ResultSet rs = ps.executeQuery();
            List<Schedule> schedules = new ArrayList<>();
            while (rs.next()) {
                schedules.add(new Schedule(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3),
                        rs.getDate(4).toLocalDate(),
                        rs.getTime(5).toLocalTime(),
                        rs.getTime(6).toLocalTime(),
                        rs.getString(7),
                        rs.getInt(8)
                ));
            }
            return schedules;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void addSchedule(int serviceID, LocalDate date, LocalTime startTime, LocalTime endTime, String location, int maxVolunteers) {
        try {
            String query = "INSERT INTO schedule(service_id, schedule_date, start_time, end_time, location, max_volunteers) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, serviceID);
            ps.setDate(2, Date.valueOf(date));
            ps.setTime(3, Time.valueOf(startTime));
            ps.setTime(4, Time.valueOf(endTime));
            ps.setString(5, location);
            ps.setInt(6, maxVolunteers);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void editSchedule(int scheduleID, LocalDate date, LocalTime startTime, LocalTime endTime, String location, int maxVolunteers) {
        try {
            String query = "UPDATE schedule SET schedule_date=?, start_time=?, end_time=?, location=?, max_volunteers=? WHERE schedule_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDate(1, Date.valueOf(date));
            ps.setTime(2, Time.valueOf(startTime));
            ps.setTime(3, Time.valueOf(endTime));
            ps.setString(4, location);
            ps.setInt(5, maxVolunteers);
            ps.setInt(6, scheduleID);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void editOrganization(int orgID, String orgName, String phoneNum, String address, String website, String mission) {
        try {
            String query = "UPDATE organization SET org_name=?, contact_info=?, address=?, website=?, mission_statement=? WHERE org_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, orgName);
            ps.setString(2, phoneNum);
            ps.setString(3, address);
            ps.setString(4, website);
            ps.setString(5, mission);
            ps.setInt(6, orgID);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void editVolunteer(int volID, String fName, String lName, String email, String phoneNum, String status) {
        try {
            String query = "UPDATE volunteer SET first_name=?, last_name=?, email=?, phone_number=?, status=? WHERE volunteer_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, fName);
            ps.setString(2, lName);
            ps.setString(3, email);
            ps.setString(4, phoneNum);
            ps.setString(5, status);
            ps.setInt(6, volID);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    private static int getVolunteerCount(int schedID) {
        try {
            String query = "SELECT COUNT(*) FROM volunteer_participation WHERE schedule_id=? AND confirmation_status='confirmed'";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, schedID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }


    private static boolean isRegisteredToSchedule(int volID, int schedID) {
        try {
            String query = "SELECT COUNT(*) FROM volunteer_participation WHERE volunteer_id=? AND schedule_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, volID);
            ps.setInt(2, schedID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // Returns true if the count is greater than 0
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }


    public static boolean registerToSchedule(int volID, int schedID) {
        // Check if the volunteer is already registered
        if (isRegisteredToSchedule(volID, schedID)) {
            GUI.showError("You are already registered for this schedule.");
            return false;
        }


        // Get the max volunteers for the schedule
        Schedule schedule = Data.getScheduleById(schedID); // Assuming you have a method to get schedule by ID
        if (schedule == null) {
            GUI.showError("Schedule not found.");
            return false;
        }


        int currentVolunteerCount = getVolunteerCount(schedID);
        if (currentVolunteerCount >= schedule.getMaxVolunteers()) {
            GUI.showError("The schedule is full.");
            return false;
        }


        // If all conditions are met, create a volunteer participation
        try {
            String query = "INSERT INTO volunteer_participation(volunteer_id, schedule_id, confirmation_status, role) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, volID);
            ps.setInt(2, schedID);
            ps.setString(3, "Pending"); // Default confirmation status
            ps.setString(4, "Participant"); // Default role
            ps.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void confirmVolunteerParticipation(int volID, int schedID, String role) {
        try {
            String query = "UPDATE volunteer_participation SET confirmation_status='Confirmed', role=? WHERE volunteer_id=? AND schedule_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, role);
            ps.setInt(2, volID);
            ps.setInt(3, schedID);
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void createVolunteerHours(int volID, int schedID, int hoursLogged) {
        LocalDate dateLogged = LocalDate.now();
        try {
            String query = "INSERT INTO volunteer_hours(volunteer_id, schedule_id, hours_logged, date_logged) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, volID);
            ps.setInt(2, schedID);
            ps.setInt(3, hoursLogged);
            ps.setDate(4, Date.valueOf(dateLogged));
            ps.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


