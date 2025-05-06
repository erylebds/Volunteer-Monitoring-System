package View;

import Controller.VolunteerController;
import Model.Organization;
import Model.Session;
import Model.Volunteer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class OrganizationView {
    public static void organizationView() {
        // Main Frame Setup
        JFrame organizationFrame = new JFrame("Organization");
        organizationFrame.setSize(1000, 700);
        organizationFrame.setLocationRelativeTo(null);
        organizationFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        organizationFrame.setLayout(new BorderLayout());

        //Navigation Panel
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 5));
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        navigationPanel.setBackground(new Color(11, 80, 140));
        navigationPanel.setPreferredSize(new Dimension(150, 0));

        //NAvigation Buttons
        JButton ServiceButton = new JButton("Service");
        JButton volunteersButton = new JButton("Volunteers");
        JButton volunteerLogsButton = new JButton("Logs");
        JButton organizationProfileButton = new JButton("Profile");
        JButton logoutButton = new JButton("Logout");

        //Customize buttons
        customizeButton(ServiceButton);
        customizeButton(volunteersButton);
        customizeButton(volunteerLogsButton);
        customizeButton(organizationProfileButton);
        customizeButton(logoutButton);

        //Add navigation panel contents to panel
        navigationPanel.add(ServiceButton);
        navigationPanel.add(volunteersButton);
        navigationPanel.add(volunteerLogsButton);
        navigationPanel.add(organizationProfileButton);
        navigationPanel.add(logoutButton);

        organizationFrame.add(navigationPanel, BorderLayout.WEST);

        //Main panel and card layout
        CardLayout cardLayout = new CardLayout();
        JPanel contentPanel = new JPanel(cardLayout);

        //Spacing between main panel and nav panel
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        organizationFrame.add(contentPanel, BorderLayout.CENTER);

        //Create Panels for CardLayout
        JPanel communityServicePanel = createServicePanel();
        JPanel volunteersPanel = createVolunteersPanel();
        JPanel volunteerLogsPanel = createVolunteerLogsPanel();
        JPanel organizationProfilePanel = createOrganizationProfile();

        //Add Panels to main panel of the frame
        contentPanel.add(communityServicePanel, "Service");
        contentPanel.add(volunteersPanel, "Volunteers");
        contentPanel.add(volunteerLogsPanel, "VolunteerLogs");
        contentPanel.add(organizationProfilePanel, "OrganizationProfile");

        //Set the default view as community service panel
        cardLayout.show(contentPanel, "CommunityService");

        //Button Functions
        ServiceButton.addActionListener(e -> cardLayout.show(contentPanel, "Service"));
        volunteersButton.addActionListener(e -> cardLayout.show(contentPanel, "Volunteers"));
        volunteerLogsButton.addActionListener(e -> cardLayout.show(contentPanel, "VolunteerLogs"));
        organizationProfileButton.addActionListener(e -> cardLayout.show(contentPanel, "OrganizationProfile"));

        logoutButton.addActionListener(e -> {
            organizationFrame.dispose();
            LoginView.organizationLoginView();
        });

        organizationFrame.setVisible(true);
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

    //Create Panels for Each Button
    public static JPanel createServicePanel() {
        JPanel communityServicePanel = new JPanel(new BorderLayout());
        Color baseColor = Color.decode("#F1CC5C");
        communityServicePanel.setBackground(baseColor);
        communityServicePanel.setPreferredSize(new Dimension(820, 700));

        //Top Bar Panel
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(820, 60));
        topBar.setOpaque(false); //Transparent top bar
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));//Padding

        //Title Label
        JLabel label = new JLabel("Community Service");
        label.setFont(new Font("Inclusive Sans", Font.PLAIN, 20));
        topBar.add(label, BorderLayout.WEST);

        //Place Search Components on upper right corner of the top bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setOpaque(false); //Transparent search panel

        JTextField searchBar = new JTextField(20);
        JButton searchButton = new JButton("🔍");

        //Search Components Customization
        RoundedBorder.createTextFieldRoundedBorder(searchBar,10, Color.WHITE, Color.BLACK);
        Color searchButtonColor = new Color(255, 153, 51);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBorder(RoundedBorder.createButtonRoundedBorder(searchButton, 10, searchButtonColor));
        searchButton.setContentAreaFilled(false);
        searchButton.setBorderPainted(false);

        searchPanel.add(searchBar);
        searchPanel.add(searchButton);

        //JTable for Community Service

        //Schedule Panel for Community Service
        JPanel schedulePanel = new JPanel(new BorderLayout());
        schedulePanel.setPreferredSize(new Dimension(820, 700)); //Size of panel
        schedulePanel.setOpaque(false); //Set transparent background

        //Schedule Information Panel
        JPanel informationPanel = new JPanel(new GridBagLayout());
        informationPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 0;

        //Schedule ID Label
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Schedule ID:"), gbc);

        //Schedule ID Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        JLabel volunteerID = new JLabel("1234");
        informationPanel.add(volunteerID, gbc);

        //Schedule Date Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Schedule Date:"), gbc);

        //Schedule Date Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel("April 20, 2025"), gbc);

        //Start Time Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Start Time:"), gbc);

        //Start Time Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel("1am"), gbc);

        //End Time Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("End Time:"), gbc);

        //End Time Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel("3am"), gbc);

        //Phone Number Label
        gbc.gridy = 0;
        gbc.gridx = 3;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Phone Number:"), gbc);

        //Phone Number Database
        gbc.gridy = 0;
        gbc.gridx = 4;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel("12345678912"), gbc);

        //Max Volunteers Label
        gbc.gridy = 1;
        gbc.gridx = 3;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Max Volunteers:"), gbc);

        //Max Volunteers Database
        gbc.gridy = 1;
        gbc.gridx = 4;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel("5"), gbc);

        //Register Community Service Button Panel
        JButton registerCommunityServiceButton = new JButton("Register");
        gbc.gridy = 3;
        gbc.gridx = 15;
        gbc.insets = new Insets(15, 200, 0, 0);
        informationPanel.add(registerCommunityServiceButton, gbc);

        schedulePanel.add(informationPanel, BorderLayout.SOUTH);

        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        southPanel.setPreferredSize(new Dimension(820, 180));
        southPanel.setOpaque(false);
        southPanel.add(informationPanel);
        schedulePanel.add(southPanel, BorderLayout.SOUTH);

        topBar.add(searchPanel, BorderLayout.EAST);
        communityServicePanel.add(topBar, BorderLayout.NORTH);
        communityServicePanel.add(schedulePanel, BorderLayout.SOUTH);

        return communityServicePanel;
    }

    //CHANGE METHOD NAME

    public static JPanel createVolunteersPanel() {
        JPanel volunteersPanel = new JPanel(new BorderLayout());
        Color baseColor = Color.decode("#F1CC5C"); // Yellowish color
        volunteersPanel.setBackground(baseColor);

        JLabel label = new JLabel("Volunteer Participation");
        label.setFont(new Font("Arial", Font.BOLD, 16));
        volunteersPanel.add(label, BorderLayout.CENTER);

        return volunteersPanel;
    }

//CHANGE METHOD NAME
    public static JPanel createVolunteerLogsPanel() {
        JPanel volunteerLogsPanel = new JPanel(new BorderLayout());

        return volunteerLogsPanel;
    }

    public static JPanel createOrganizationProfile() {
        JPanel profilePanel = new JPanel(new BorderLayout());
        Color baseColor = Color.decode("#F1CC5C");
        profilePanel.setBackground(baseColor);
        profilePanel.setPreferredSize(new Dimension(820, 700));

        //Top Bar Panel
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(820, 50));
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel labelP = new JLabel("Organization Profile");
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

        //Add the image to the profile picture panel using a JLabel
        JLabel profileLabel = new JLabel(profile);
        profilePicturePanel.add(profileLabel, BorderLayout.CENTER);

        //Gather Volunteer Information from the Database
        Organization currentOrganization = Session.getLoggedInOrganization();

        //Profile Information Panel
        JPanel informationPanel = new JPanel(new GridBagLayout());
        informationPanel.setOpaque(false);

        //Text Components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 0;

        //Organization ID Label
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Organization ID:"), gbc);

        //Organization ID Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(String.valueOf(currentOrganization.getOrgID())), gbc);

        //Organization Name Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Organization Name:"), gbc);

        //Organization Name Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentOrganization.getOrgName()), gbc);

        //Contact Info Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Contact Info:"), gbc);

        //Contact Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentOrganization.getContactInfo()), gbc);

        //Website Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Website:"), gbc);

        //Website Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentOrganization.getWebsite()), gbc);

        //Address Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Address:"), gbc);

        //Address Information from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentOrganization.getAddress()), gbc);

        //Mission Statement Label
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        informationPanel.add(new JLabel("Mission Statement:"), gbc);

        //Mission Statement from Database
        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        informationPanel.add(new JLabel(currentOrganization.getMissionStatement()), gbc);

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
        JFrame editProfileFrame = new JFrame("Edit Organization Profile");
        editProfileFrame.setSize(500, 350);
        editProfileFrame.setLocationRelativeTo(null);
        editProfileFrame.setLayout(new BorderLayout());

        Volunteer currentUser = Session.getLoggedInVolunteer();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = 0;

        //Organization
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        mainPanel.add(new JLabel("Organization Name:"), gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        JTextField emailField = new JTextField(currentUser.getEmail());
        emailField.setPreferredSize(new Dimension(200, 25));
        emailField.setEditable(false);
        RoundedBorder.createTextFieldRoundedBorder(emailField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(emailField, gbc);

        //Contact Information
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 50);
        mainPanel.add(new JLabel("Contact Information:"), gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(10, 5, 10, 20);
        JPasswordField passwordField = new JPasswordField(currentUser.getPassword());
        passwordField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(passwordField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(passwordField, gbc);

        //Website
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Website:"), gbc);

        gbc.gridx = 1;
        JTextField firstNameField = new JTextField(currentUser.getFirstName());
        firstNameField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(firstNameField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(firstNameField, gbc);

        //Address
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Address:"), gbc);

        gbc.gridx = 1;
        JTextField lastNameField = new JTextField(currentUser.getLastName());
        lastNameField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(lastNameField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(lastNameField, gbc);

        //Mission Statement
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Mission Statement:"), gbc);

        gbc.gridx = 1;
        JTextField phoneField = new JTextField(currentUser.getPhoneNumber());
        phoneField.setPreferredSize(new Dimension(200, 25));
        RoundedBorder.createTextFieldRoundedBorder(phoneField, 10, Color.WHITE, Color.BLACK);
        mainPanel.add(phoneField, gbc);

        //Buttons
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