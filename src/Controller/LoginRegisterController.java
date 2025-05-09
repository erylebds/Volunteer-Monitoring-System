package Controller;

import Model.Session;
import Model.Volunteer;
import Model.Organization;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginRegisterController {
    public static boolean login(String email, String password) {
        String query = "SELECT * FROM volunteer WHERE email = ? AND password = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            //Gather Info of the Current User
            if (rs.next()) {
                int volunteerId = rs.getInt("volunteer_id");
                String passworddb = rs.getString("password");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String phone = rs.getString("phone_number");
                String status = rs.getString("status");
                String dateJoined = rs.getString("date_joined");

                //Save Information of User from the Database to the Object class
                Volunteer volunteer = new Volunteer();
                volunteer.setId(volunteerId);
                volunteer.setPassword(passworddb);
                volunteer.setFirstName(firstName);
                volunteer.setLastName(lastName);
                volunteer.setEmail(email);
                volunteer.setPhoneNumber(phone);
                volunteer.setStatus(status);
                volunteer.setDateJoined(dateJoined);

                // Store volunteer in session
                Session.setLoggedInVolunteer(volunteer);

                System.out.println("Login successful!");
                return true;
            } else {
                System.out.println("Invalid username or password.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    public static boolean loginOrganization(String orgName, String password) {
        String query = "SELECT * FROM organization WHERE org_name = ? AND password = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, orgName);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            // Gather Info of the Current User
            if (rs.next()) {
                int orgId = rs.getInt("org_id");
                String contactInfo = rs.getString("contact_info");
                String address = rs.getString("address");
                String website = rs.getString("website");
                String missionStatement = rs.getString("mission_statement");

                // Save Information of User from the Database to the Object class
                Organization organization = new Organization();
                organization.setOrgID(orgId);
                organization.setContactInfo(contactInfo);
                organization.setAddress(address);
                organization.setWebsite(website);
                organization.setMissionStatement(missionStatement);

                // Store organization in session
                Session.setLoggedInOrganization(organization);

                System.out.println("Login successful for organization ID: " + orgId);
                return true;
            } else {
                System.out.println("Invalid username or password.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    public static boolean register(String email, String password, String firstName, String lastName, String phone) {
        String query = "INSERT INTO volunteer (first_name, last_name, email, password, phone_number, status, date_joined) VALUES (?, ?, ?, ?, ?, 'Active', NOW())";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, password);
            stmt.setString(5, phone);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Register error: " + e.getMessage());
            return false;
        }
    }
}