package View;

import Controller.VolunteerController;
import Model.Schedule;
import Model.Session;
import Model.Volunteer;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

import static Controller.VolunteerController.updateSchedulePanel;

public class VolunteerView {
    public static void volunteerView() {
        // Main Frame Setup
        JFrame volunteerFrame = new JFrame("Volunteer");
        volunteerFrame.setSize(1000, 700);
        volunteerFrame.setLocationRelativeTo(null);
        volunteerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        volunteerFrame.setLayout(new BorderLayout());

        //Navigation Panel
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 5));
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        navigationPanel.setBackground(new Color(11, 80, 140));
        navigationPanel.setPreferredSize(new Dimension(150, 0));

        //NAvigation Buttons
        JButton communityServiceButton = new JButton("Service");
        JButton volunteerParticipationButton = new JButton("Participation");
        JButton volunteerProfileButton = new JButton("Profile");
        JButton logoutButton = new JButton("Logout");

        //Customize buttons
        customizeButton(communityServiceButton);
        customizeButton(volunteerParticipationButton);
        customizeButton(volunteerProfileButton);
        customizeButton(logoutButton);

        //Add navigation panel contents to panel
        navigationPanel.add(communityServiceButton);
        navigationPanel.add(volunteerParticipationButton);
        navigationPanel.add(volunteerProfileButton);
        navigationPanel.add(logoutButton);

        volunteerFrame.add(navigationPanel, BorderLayout.WEST);

        //Main panel and card layout
        CardLayout cardLayout = new CardLayout();
        JPanel contentPanel = new JPanel(cardLayout);

        //Spacing between main panel and nav panel
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        volunteerFrame.add(contentPanel, BorderLayout.CENTER);

        //Create Panels for CardLayout
        JPanel communityServicePanel = createCommunityServicePanel();
        JPanel participationPanel = createParticipationPanel();
        JPanel volunteerProfilePanel = createVolunteerProfile();
        //Add Panels to main panel of the frame
        contentPanel.add(communityServicePanel, "CommunityService");
        contentPanel.add(participationPanel, "Participation");
        contentPanel.add(volunteerProfilePanel, "VolunteerProfile");

        //Set the default view as community service panel
        cardLayout.show(contentPanel, "CommunityService");

        //Button Functions
        communityServiceButton.addActionListener(e -> cardLayout.show(contentPanel, "CommunityService"));
        volunteerParticipationButton.addActionListener(e -> cardLayout.show(contentPanel, "Participation"));
        volunteerProfileButton.addActionListener(e -> cardLayout.show(contentPanel, "VolunteerProfile"));

        logoutButton.addActionListener(e -> {
            volunteerFrame.dispose();
            LoginView.loginView();
        });

        volunteerFrame.setVisible(true);
    }


    //Method for button customization for nav panel
    public static void customizeButton(JButton button) {
        Color hexColor = Color.decode("#50A3CC");
        button.setPreferredSize(new Dimension(140, 40));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(RoundedBorder.createButtonRoundedBorder(button, 10, hexColor));
    }

    public static JPanel createCommunityServicePanel() {
       //HEART COMMIT

    private static JPanel createParticipationPanel() {
        JPanel participationPanel = new JPanel(new BorderLayout());
        participationPanel.setBackground(new Color(241, 195, 91));
        return participationPanel;
    }

    public static JPanel createVolunteerProfile() {
        JPanel profilePanel = new JPanel(new BorderLayout());
        Color baseColor = Color.decode("#F1CC5C");
        profilePanel.setBackground(baseColor);
        profilePanel.setPreferredSize(new Dimension(820, 700));

        //Top Bar Panel
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(820, 50));
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel labelP = new JLabel("Volunteer Profile");
        labelP.setFont(new Font("Inclusive Sans", Font.PLAIN, 20));
        topBar.add(labelP, BorderLayout.WEST);

        // Volunteer Profile Content Panel
        JPanel profileContentPanel = RoundedBorder.createRoundedPanel(20, Color.WHITE, Color.WHITE);
        profileContentPanel.setLayout(new BorderLayout());

        // Profile Picture Panel
        JPanel profilePicturePanel = new JPanel(new BorderLayout());
        profilePicturePanel.setOpaque(false);
        profilePicturePanel.setPreferredSize(new Dimension(100, 100));
        profileContentPanel.add(profilePicturePanel, BorderLayout.WEST);

        // Profile Icon
        ImageIcon profileIconFile = new ImageIcon("res/profileIcon.png");
        Image profileIcon = profileIconFile.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH); // Optional: scale image
        Icon profile = new ImageIcon(profileIcon);

        // Add the image to the profile picture panel using a JLabel
        JLabel profileLabel = new JLabel(profile);
        profilePicturePanel.add(profileLabel, BorderLayout.CENTER);

        //Gather Volunteer Information from the Database
        Volunteer currentVolunteer = Session.getLoggedInVolunteer();

        //Profile Information Panel
        JPanel informationPanel = new JPanel(new GridBagLayout());
        informationPanel.setOpaque(false);

        //Text Components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 0;

        //Volunteer ID Label
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Volunteer ID:"), gbc);

        //Volunteer ID Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(String.valueOf(currentVolunteer.getId())), gbc);

        //First Name Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("First Name:"), gbc);

        //First Name Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentVolunteer.getFirstName()), gbc);

        //Last Name Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Last Name:"), gbc);

        //Last Name Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentVolunteer.getLastName()), gbc);

        //Email Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Email:"), gbc);

        //Email Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentVolunteer.getEmail()), gbc);

        //Phone Number Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Phone Number:"), gbc);

        //Phone Number Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentVolunteer.getPhoneNumber()), gbc);

        //Status Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Status:"), gbc);

        //Status Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentVolunteer.getStatus()), gbc);

        //Date Joined Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Date Joined:"), gbc);

        //Date Joined Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(String.valueOf(currentVolunteer.getDateJoined())), gbc);

        JButton editProfile = new JButton("Edit Profile");
        profileContentPanel.add(editProfile, BorderLayout.SOUTH);
        profileContentPanel.add(informationPanel, BorderLayout.CENTER);

        //Button Function
        editProfile.addActionListener((ActionEvent e) -> {
            editProfile(informationPanel);
        });

        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setOpaque(false);
        wrapperPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        wrapperPanel.add(profileContentPanel, BorderLayout.CENTER);

        profilePanel.add(topBar, BorderLayout.NORTH);
        profilePanel.add(wrapperPanel, BorderLayout.CENTER);

        return profilePanel;
    }

    public static void editProfile(JPanel informationPanel) {
        JFrame editProfileFrame = new JFrame("Edit Volunteer Profile");
        editProfileFrame.setSize(500, 350);
        editProfileFrame.setLocationRelativeTo(null);
        editProfileFrame.setLayout(new BorderLayout());

        Volunteer currentUser = Session.getLoggedInVolunteer();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 0;

        // Email
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        mainPanel.add(new JLabel("Email Address:"), gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        JTextField emailField = new JTextField(currentUser.getEmail());
        emailField.setPreferredSize(new Dimension(200, 25));
        emailField.setEditable(false);
        RoundedBorder.createTextFieldRoundedBorder(emailField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(emailField, gbc);

        // Password
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        mainPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        JPasswordField passwordField = new JPasswordField(currentUser.getPassword());
        passwordField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(passwordField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(passwordField, gbc);

        // First Name
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("First Name:"), gbc);

        gbc.gridx = 1;
        JTextField firstNameField = new JTextField(currentUser.getFirstName());
        firstNameField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(firstNameField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(firstNameField, gbc);

        // Last Name
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Last Name:"), gbc);

        gbc.gridx = 1;
        JTextField lastNameField = new JTextField(currentUser.getLastName());
        lastNameField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(lastNameField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(lastNameField, gbc);

        // Phone
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Phone Number:"), gbc);

        gbc.gridx = 1;
        JTextField phoneField = new JTextField(currentUser.getPhoneNumber());
        phoneField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(phoneField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(phoneField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.setForeground(Color.WHITE);
        saveButton.setBorder(RoundedBorder.createButtonRoundedBorder(saveButton, 10, new Color(102, 153, 204)));

        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBorder(RoundedBorder.createButtonRoundedBorder(cancelButton, 10, new Color(255, 153, 51)));

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // Save button logic
        saveButton.addActionListener(e -> {
            String password = new String(passwordField.getPassword());
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String phone = phoneField.getText();

            if (password.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(editProfileFrame, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                currentUser.setPassword(password);
                currentUser.setFirstName(firstName);
                currentUser.setLastName(lastName);
                currentUser.setPhoneNumber(phone);

                boolean success = VolunteerController.updateVolunteerProfile(currentUser);

                if (success) {
                    Session.setLoggedInVolunteer(currentUser);
                    JOptionPane.showMessageDialog(editProfileFrame, "Edit successful!");
                    editProfileFrame.dispose();

                    VolunteerController.refreshVolunteerProfile(informationPanel);
                } else {
                    JOptionPane.showMessageDialog(editProfileFrame, "Edit failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelButton.addActionListener(e -> editProfileFrame.dispose());

        JPanel wrapPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        wrapPanel.add(mainPanel);

        JPanel wrapButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        wrapButtonPanel.add(buttonPanel);

        editProfileFrame.add(wrapPanel, BorderLayout.CENTER);
        editProfileFrame.add(wrapButtonPanel, BorderLayout.SOUTH);
        editProfileFrame.setVisible(true);
    }
}