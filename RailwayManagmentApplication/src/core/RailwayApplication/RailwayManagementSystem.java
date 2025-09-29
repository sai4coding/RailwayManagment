package core.RailwayApplication;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class RailwayManagementSystem extends JFrame {
    private User currentUser;
    private JLabel bookingConfirmationLabel;
    private ArrayList<Train> trains;
    private ArrayList<Bookingclass> bookings;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    public RailwayManagementSystem() {
        // Initialize data
        trains = new ArrayList<>();
        bookings = new ArrayList<>();
        initializeTrains();

        // Setup main frame
        setTitle("🚂 Railway Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Setup card layout
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
        add(contentPanel);

        // Initialize components
        bookingConfirmationLabel = new JLabel("");
        setupUI();
    }

    private void initializeTrains() {
        trains.add(new Train(101, "Rajdhani Express", "Mumbai", "Delhi", 100, 1500.0, "06:00", "22:00"));
        trains.add(new Train(102, "Shatabdi Express", "Delhi", "Bangalore", 80, 2000.0, "08:00", "18:00"));
        trains.add(new Train(103, "Duronto Express", "Chennai", "Kolkata", 120, 1800.0, "15:00", "06:00"));
        trains.add(new Train(104, "Garib Rath", "Hyderabad", "Mumbai", 90, 1200.0, "20:00", "12:00"));
        trains.add(new Train(105, "Vande Bharat", "Bangalore", "Chennai", 150, 2500.0, "07:00", "13:00"));
    }

    private void setupUI() {
        contentPanel.add(createLoginPanel(), "login");
        contentPanel.add(createMainMenuPanel(), "mainMenu");
        contentPanel.add(createBookingPanel(), "booking");
        contentPanel.add(createMyBookingsPanel(), "myBookings");
        cardLayout.show(contentPanel, "login");
    }

    private JPanel createLoginPanel() {
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(245, 245, 250));
        
        // Welcome Banner
        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(new Color(79, 138, 177, 39));
        JLabel titleLabel = new JLabel("Welcome to Railway Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        bannerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Login Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Login form components
        JLabel loginLabel = new JLabel("Login to Your Account");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        
        // Style text fields
        usernameField.setPreferredSize(new Dimension(250, 30));
        passwordField.setPreferredSize(new Dimension(250, 30));

        // Add components
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(loginLabel, gbc);
        
        gbc.gridy = 1; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(41, 128, 185));
        loginButton.setForeground(Color.WHITE);
        loginButton.setPreferredSize(new Dimension(200, 35));
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        formPanel.add(loginButton, gbc);

        // Help text
        JLabel helpLabel = new JLabel("Default credentials: user/pass");
        helpLabel.setForeground(Color.GRAY);
        gbc.gridy = 4;
        formPanel.add(helpLabel, gbc);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            if (username.equals("user") && password.equals("pass")) {
                currentUser = new User(username, password);
                cardLayout.show(contentPanel, "mainMenu");
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Invalid credentials!\nPlease use: user/pass", 
                    "Login Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(new Color(245, 245, 250));
        mainPanel.add(bannerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        loginPanel.add(mainPanel);
        return loginPanel;
    }

    private JPanel createMainMenuPanel() {
        JPanel mainMenuPanel = new JPanel(new BorderLayout(0, 20));
        mainMenuPanel.setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        
        JLabel welcomeLabel = new JLabel("Welcome" + (currentUser != null ? ", " + currentUser.getUsername() : ""));
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        
        JButton logoutButton = new JButton("Logout");
        styleButton(logoutButton);
        logoutButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        // Menu Options Panel
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBackground(new Color(245, 245, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Create and style menu buttons
        JButton bookTicketButton = createMenuButton("🎫 Book New Ticket", "booking");
        JButton myBookingsButton = createMenuButton("📋 My Bookings", "myBookings");
        
        gbc.gridx = 0; gbc.gridy = 0;
        menuPanel.add(bookTicketButton, gbc);
        gbc.gridy = 1;
        menuPanel.add(myBookingsButton, gbc);

        // Add action listeners
        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                currentUser = null;
                cardLayout.show(contentPanel, "login");
            }
        });

        mainMenuPanel.add(headerPanel, BorderLayout.NORTH);
        mainMenuPanel.add(menuPanel, BorderLayout.CENTER);
        
        return mainMenuPanel;
    }

    private JButton createMenuButton(String text, String destination) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(300, 50));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(41, 128, 185));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> cardLayout.show(contentPanel, destination));
        return button;
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(41, 128, 185));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JPanel createBookingPanel() {
        JPanel bookingPanel = new JPanel(new BorderLayout(0, 20));
        bookingPanel.setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        
        JLabel titleLabel = new JLabel("Book Train Tickets", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] cities = {"Select City", "Mumbai", "Delhi", "Bangalore", "Chennai", "Kolkata", "Hyderabad"};
        JComboBox<String> sourceBox = new JComboBox<>(cities);
        JComboBox<String> destBox = new JComboBox<>(cities);
        JTextField dateField = new JTextField(12);
        dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        
        // Style components
        sourceBox.setPreferredSize(new Dimension(150, 30));
        destBox.setPreferredSize(new Dimension(150, 30));
        dateField.setPreferredSize(new Dimension(150, 30));
        
        JButton searchButton = new JButton("🔍 Search Trains");
        styleButton(searchButton);
        searchButton.setPreferredSize(new Dimension(150, 30));

        // Add components with labels
        searchPanel.add(new JLabel("From:"));
        searchPanel.add(sourceBox);
        searchPanel.add(new JLabel("To:"));
        searchPanel.add(destBox);
        searchPanel.add(new JLabel("Date (yyyy-MM-dd):"));
        searchPanel.add(dateField);
        searchPanel.add(searchButton);
        
        // Train List Panel
        JPanel trainListPanel = new JPanel(new BorderLayout());
        trainListPanel.setBackground(Color.WHITE);
        trainListPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        DefaultListModel<Train> trainListModel = new DefaultListModel<>();
        JList<Train> trainList = new JList<>(trainListModel);
        trainList.setFont(new Font("Arial", Font.PLAIN, 14));
        trainList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        trainList.setCellRenderer(new TrainListCellRenderer());
        
        // Booking Controls
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlsPanel.setBackground(Color.WHITE);
        
        JButton bookButton = new JButton("✅ Book Selected Train");
        JButton backButton = new JButton("⬅️ Back to Menu");
        
        styleButton(bookButton);
        styleButton(backButton);
        
        bookButton.setPreferredSize(new Dimension(200, 35));
        backButton.setPreferredSize(new Dimension(200, 35));
        
        controlsPanel.add(bookButton);
        controlsPanel.add(backButton);

        // Action Listeners
        searchButton.addActionListener(e -> {
            trainListModel.clear();
            String source = (String) sourceBox.getSelectedItem();
            String dest = (String) destBox.getSelectedItem();
            
            if ("Select City".equals(source) || "Select City".equals(dest)) {
                JOptionPane.showMessageDialog(this, "Please select both source and destination cities!");
                return;
            }
            
            if (source.equals(dest)) {
                JOptionPane.showMessageDialog(this, "Source and destination cannot be the same!");
                return;
            }
            
            for (Train train : trains) {
                if (train.getSource().equals(source) && train.getDestination().equals(dest)) {
                    trainListModel.addElement(train);
                }
            }
            
            if (trainListModel.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No direct trains found between " + source + " and " + dest + ".\nPlease try different cities.",
                    "No Trains Found",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });

        bookButton.addActionListener(e -> {
            Train selectedTrain = trainList.getSelectedValue();
            if (selectedTrain != null) {
                String travelDate = dateField.getText();
                try {
                    new SimpleDateFormat("yyyy-MM-dd").parse(travelDate);
                    if (selectedTrain.getSeatsAvailable() > 0) {
                        Bookingclass booking = new Bookingclass(currentUser, selectedTrain, travelDate);
                        bookings.add(booking);
                        JOptionPane.showMessageDialog(this, 
                            "Booking Confirmed!\n\n" + booking.toString(),
                            "Booking Success",
                            JOptionPane.INFORMATION_MESSAGE);
                        cardLayout.show(contentPanel, "mainMenu");
                    } else {
                        JOptionPane.showMessageDialog(this, "Sorry, no seats available!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Please enter date in yyyy-MM-dd format!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a train!");
            }
        });

        backButton.addActionListener(e -> cardLayout.show(contentPanel, "mainMenu"));

        // Layout
        trainListPanel.add(new JScrollPane(trainList), BorderLayout.CENTER);
        trainListPanel.add(controlsPanel, BorderLayout.SOUTH);

        bookingPanel.add(headerPanel, BorderLayout.NORTH);
        bookingPanel.add(searchPanel, BorderLayout.CENTER);
        bookingPanel.add(trainListPanel, BorderLayout.SOUTH);
        
        return bookingPanel;
    }

    private JPanel createMyBookingsPanel() {
        JPanel myBookingsPanel = new JPanel(new BorderLayout(0, 20));
        myBookingsPanel.setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        
        JLabel titleLabel = new JLabel("My Bookings", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Bookings List Panel
        JPanel bookingsListPanel = new JPanel(new BorderLayout(0, 10));
        bookingsListPanel.setBackground(Color.WHITE);
        bookingsListPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        DefaultListModel<Bookingclass> bookingListModel = new DefaultListModel<>();
        JList<Bookingclass> bookingList = new JList<>(bookingListModel);
        bookingList.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Add bookings to list
        for (Bookingclass booking : bookings) {
            if (booking.getUser().equals(currentUser)) {
                bookingListModel.addElement(booking);
            }
        }

        // Controls Panel
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlsPanel.setBackground(Color.WHITE);
        
        JButton backButton = new JButton("⬅️ Back to Menu");
        JButton cancelButton = new JButton("❌ Cancel Selected Booking");
        
        styleButton(backButton);
        styleButton(cancelButton);
        
        backButton.setPreferredSize(new Dimension(200, 35));
        cancelButton.setPreferredSize(new Dimension(200, 35));
        
        controlsPanel.add(cancelButton);
        controlsPanel.add(backButton);

        // Action Listeners
        cancelButton.addActionListener(e -> {
            Bookingclass selectedBooking = bookingList.getSelectedValue();
            if (selectedBooking != null) {
                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this booking?\n\n" + selectedBooking.toString(),
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    selectedBooking.cancelBooking();
                    bookings.remove(selectedBooking);
                    bookingListModel.removeElement(selectedBooking);
                    JOptionPane.showMessageDialog(this, "Booking cancelled successfully!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a booking to cancel!");
            }
        });

        backButton.addActionListener(e -> cardLayout.show(contentPanel, "mainMenu"));

        // Layout
        bookingsListPanel.add(new JScrollPane(bookingList), BorderLayout.CENTER);
        bookingsListPanel.add(controlsPanel, BorderLayout.SOUTH);

        myBookingsPanel.add(headerPanel, BorderLayout.NORTH);
        myBookingsPanel.add(bookingsListPanel, BorderLayout.CENTER);
        
        return myBookingsPanel;
    }

    private class TrainListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, 
                int index, boolean isSelected, boolean cellHasFocus) {
            Train train = (Train) value;
            String text = String.format("<html><b>%d - %s</b><br>" +
                    "From: %s | To: %s<br>" +
                    "Departure: %s | Arrival: %s<br>" +
                    "Price: ₹%.2f | Available Seats: %d</html>",
                train.getTrainNumber(), train.getTrainName(),
                train.getSource(), train.getDestination(),
                train.getDepartureTime(), train.getArrivalTime(),
                train.getTicketPrice(), train.getSeatsAvailable());
            
            JLabel label = (JLabel) super.getListCellRendererComponent(list, text, index, isSelected, cellHasFocus);
            label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            return label;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new RailwayManagementSystem().setVisible(true);
        });
    }
}
