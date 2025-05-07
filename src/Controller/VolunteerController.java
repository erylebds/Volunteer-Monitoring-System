package Controller;

import Model.Schedule;
import Model.Session;
import Model.Volunteer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VolunteerController {
    public static void populateCommunityService(JTable table) {
        // Define the query to retrieve community service data
        String query = "SELECT service_id, org_id, service_name, service_type, description FROM community_service";

        // Establish the database connection
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            // Create the table model
            DefaultTableModel model = (DefaultTableModel) table.getModel();

            // Clear any existing data in the table model before adding new rows
            model.setRowCount(0);

            // Iterate through the result set and add each row to the table model
            while (rs.next()) {
                int serviceId = rs.getInt("service_id");
                String serviceName = rs.getString("service_name");
                String serviceType = rs.getString("service_type");
                String description = rs.getString("description");

                // Add the data to the table model
                model.addRow(new Object[] { serviceId, serviceName, serviceType, description });
            }

            System.out.println("Community Service data loaded successfully.");
        } catch (SQLException e) {
            System.out.println("Error fetching community service data: " + e.getMessage());
        }
    }

    // Method to get the schedule for a selected community service
    public static Schedule getScheduleForService(String serviceId) {
        Schedule schedule = null;
        String query = "SELECT * FROM schedule WHERE service_id = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, Integer.parseInt(serviceId));  // Set the serviceId in the query

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                schedule = new Schedule(
                        rs.getInt("schedule_id"),
                        rs.getInt("service_id"),
                        rs.getInt("max_volunteers"),
                        rs.getDate("schedule_date"),
                        rs.getTime("start_time"),
                        rs.getTime("end_time"),
                        rs.getString("location")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return schedule;
    }

    public static void updateSchedulePanel(
            Schedule schedule,
            JLabel scheduleIdLabel,
            JLabel serviceIdLabel,
            JLabel dateLabel,
            JLabel maxLabel,
            JLabel startLabel,
            JLabel endLabel,
            JLabel locationLabel) {

        scheduleIdLabel.setText(String.valueOf(schedule.getScheduleId()));
        serviceIdLabel.setText(String.valueOf(schedule.getServiceId()));
        dateLabel.setText(String.valueOf(schedule.getScheduledDate()));
        maxLabel.setText(String.valueOf(schedule.getMaxVolunteers()));
        startLabel.setText(String.valueOf(schedule.getStartTime()));
        endLabel.setText(String.valueOf(schedule.getEndTime()));
        locationLabel.setText(schedule.getLocation());
    }

    public static boolean registerToCommunityService(int scheduleId) {
    Volunteer volunteer = Session.getLoggedInVolunteer();

    if (volunteer == null) {
        System.out.println("Login as volunteer");
        return false;
    }

    int volunteerId = volunteer.getId();
    String query = "INSERT INTO volunteer_participation (volunteer_id, schedule_id, confirmation_status, role) VALUES (?, ?, ?, ?)";

    try (Connection conn = DatabaseConnection.connect();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        stmt.setInt(1, volunteerId);
        stmt.setInt(2, scheduleId);
        stmt.setString(3, "Pending");
        stmt.setString(4, "Attendee");

        int rowsInserted = stmt.executeUpdate();
        return rowsInserted > 0;

    } catch (SQLException e) {
        System.out.println("Register error: " + e.getMessage());
        return false;
    }
}

    public static boolean updateVolunteerProfile(Volunteer volunteer) {
        String query = "UPDATE volunteer SET password = ?, first_name = ?, last_name = ?, phone_number = ? WHERE volunteer_id = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, volunteer.getPassword());
            stmt.setString(2, volunteer.getFirstName());
            stmt.setString(3, volunteer.getLastName());
            stmt.setString(4, volunteer.getPhoneNumber());
            stmt.setInt(5, volunteer.getId());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Error updating volunteer: " + e.getMessage());
            return false;
        }
    }

    public static void refreshVolunteerProfile(JPanel informationPanel) {
        Volunteer currentVolunteer = Session.getLoggedInVolunteer();

        // Update Labels inside the Volunteer Profile Information Panel
        JLabel volunteerIDLabel = (JLabel) informationPanel.getComponent(1); // Assuming the label is at index 1
        volunteerIDLabel.setText(String.valueOf(currentVolunteer.getId()));

        JLabel firstNameLabel = (JLabel) informationPanel.getComponent(3); // Assuming the label is at index 3
        firstNameLabel.setText(currentVolunteer.getFirstName());

        JLabel lastNameLabel = (JLabel) informationPanel.getComponent(5); // Assuming the label is at index 5
        lastNameLabel.setText(currentVolunteer.getLastName());

        JLabel emailLabel = (JLabel) informationPanel.getComponent(7); // Assuming the label is at index 7
        emailLabel.setText(currentVolunteer.getEmail());

        JLabel phoneLabel = (JLabel) informationPanel.getComponent(9); // Assuming the label is at index 9
        phoneLabel.setText(currentVolunteer.getPhoneNumber());

        JLabel statusLabel = (JLabel) informationPanel.getComponent(11); // Assuming the label is at index 11
        statusLabel.setText(currentVolunteer.getStatus());

        JLabel dateJoinedLabel = (JLabel) informationPanel.getComponent(13); // Assuming the label is at index 13
        dateJoinedLabel.setText(String.valueOf(currentVolunteer.getDateJoined()));

        informationPanel.revalidate();
        informationPanel.repaint();
    }
}