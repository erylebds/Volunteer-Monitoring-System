package Controller;

import Model.Schedule;
import Model.Session;
import Model.Volunteer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class VolunteerController {

   //HEART COMMIT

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