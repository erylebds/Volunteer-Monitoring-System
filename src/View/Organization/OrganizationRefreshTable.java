package View.Organization;

import Controller.DatabaseConnection;
import Model.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class OrganizationRefreshTable {
    public static void refreshTable(JTable table, String query, Object... params) {
        try (Connection connection = DatabaseConnection.connect();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            // Set parameters if any
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            ResultSet rs = stmt.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);  // Clear existing data

            int columnCount = rs.getMetaData().getColumnCount();

            while (rs.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    rowData[i] = rs.getObject(i + 1);
                }
                model.addRow(rowData);
            }

            System.out.println("Table refreshed successfully.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error refreshing table: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void refreshCommunityServiceTable(JTable table) {
        int orgId = Session.getLoggedInOrganizationId();
        String query = "SELECT service_id, service_name, service_type, description FROM community_service WHERE org_id = ?";
        refreshTable(table, query, orgId);
    }

    public static void refreshScheduleTable(JTable table) {
        int orgId = Session.getLoggedInOrganizationId();
        String query = """
            SELECT s.schedule_id, s.service_id, s.schedule_date, s.start_time, s.end_time, s.location, s.max_volunteers 
            FROM schedule s 
            JOIN community_service c ON s.service_id = c.service_id 
            WHERE c.org_id = ?;
            """;
        refreshTable(table, query, orgId);
    }

    public static void refreshRegisteredVolunteersTable(JTable table) {
        String query = "SELECT volunteer_id, first_name, last_name, email, phone_number, status, date_joined FROM volunteer";
        refreshTable(table, query);
    }

    public static void refreshVolunteerParticipationRequestsTable(JTable table) {
        String query = """
            SELECT 
                vp.volunteer_id, 
                vp.schedule_id, 
                s.service_id, 
                vp.confirmation_status, 
                vp.role
            FROM volunteer_participation vp
            INNER JOIN schedule s ON vp.schedule_id = s.schedule_id
            ORDER BY vp.volunteer_id;
            """;
        refreshTable(table, query);
    }

    public static void refreshVolunteerParticipationRecordsTable(JTable table) {
        String query = """
            SELECT 
                vp.volunteer_id, 
                vp.schedule_id, 
                s.service_id, 
                s.location, 
                v.first_name, 
                v.last_name, 
                v.phone_number
            FROM volunteer_participation vp
            INNER JOIN volunteer v ON vp.volunteer_id = v.volunteer_id
            INNER JOIN schedule s ON vp.schedule_id = s.schedule_id
            ORDER BY vp.volunteer_id;
            """;
        refreshTable(table, query);
    }

    public static void refreshVolunteerHourLogsTable(JTable table) {
        String query = """
            SELECT 
                vh.volunteer_id, 
                vh.schedule_id, 
                s.service_id,
                vh.hours_id, 
                vh.date_logged, 
                vh.hours_logged
            FROM volunteer_hours vh
            INNER JOIN schedule s ON vh.schedule_id = s.schedule_id
            ORDER BY vh.volunteer_id;
            """;
        refreshTable(table, query);
    }
}