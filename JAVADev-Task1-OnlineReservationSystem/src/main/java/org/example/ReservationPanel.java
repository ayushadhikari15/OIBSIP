package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;
import java.util.UUID;

public class ReservationPanel extends JPanel {
    private JTextField nameField, trainNameField, dateField, sourceField, destField;
    private JComboBox<String> trainNoBox, classBox;

    public ReservationPanel() {
        setLayout(new GridLayout(8, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(new JLabel("Passenger Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Train Number:"));
        trainNoBox = new JComboBox<>(getTrainNumbers());
        add(trainNoBox);

        add(new JLabel("Train Name (Auto):"));
        trainNameField = new JTextField();
        trainNameField.setEditable(false);
        add(trainNameField);

        add(new JLabel("Class Type:"));
        String[] classes = {"1AC", "2AC", "3AC", "Sleeper"};
        classBox = new JComboBox<>(classes);
        add(classBox);

        add(new JLabel("Journey Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Source Station:"));
        sourceField = new JTextField();
        add(sourceField);

        add(new JLabel("Destination Station:"));
        destField = new JTextField();
        add(destField);

        JButton bookBtn = new JButton("Book Ticket");
        add(new JLabel());
        add(bookBtn);

        trainNoBox.addActionListener(e -> fetchTrainName());
        bookBtn.addActionListener(e -> bookTicket());
    }

    private Vector<String> getTrainNumbers() {
        Vector<String> trains = new Vector<>();
        trains.add("-- Select Train --");
        String query = "SELECT train_no FROM trains";

        try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                trains.add(rs.getString("train_no"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return trains;
    }

    private void fetchTrainName() {
        String selectedTrainNo = trainNoBox.getSelectedItem().toString();

        if (selectedTrainNo.equals("-- Select Train --")) {
            trainNameField.setText("");
            return;
        }

        String query = "SELECT train_name FROM trains WHERE train_no = ?";
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, selectedTrainNo);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                trainNameField.setText(rs.getString("train_name"));
            } else {
                trainNameField.setText("Train Not Found");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void bookTicket() {
        if (trainNoBox.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select a valid Train Number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (nameField.getText().isEmpty() || dateField.getText().isEmpty() ||
                sourceField.getText().isEmpty() || destField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!dateField.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Invalid Date Format! Use YYYY-MM-DD", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedTrainNo = trainNoBox.getSelectedItem().toString();
        String pnr = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        String query = "INSERT INTO reservations (pnr, passenger_name, train_no, class_type, journey_date, source, destination) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, pnr);
            pstmt.setString(2, nameField.getText());
            pstmt.setString(3, selectedTrainNo);
            pstmt.setString(4, classBox.getSelectedItem().toString());
            pstmt.setString(5, dateField.getText());
            pstmt.setString(6, sourceField.getText());
            pstmt.setString(7, destField.getText());

            pstmt.executeUpdate();

            String details = String.format("Ticket Booked Successfully!\n\nPNR: %s\nName: %s\nTrain: %s - %s\nDate: %s\nRoute: %s to %s",
                    pnr, nameField.getText(), selectedTrainNo, trainNameField.getText(), dateField.getText(), sourceField.getText(), destField.getText());

            JTextArea textArea = new JTextArea(details);
            textArea.setFont(new Font("Arial", Font.BOLD, 16));
            textArea.setOpaque(false);
            textArea.setEditable(false);

            JOptionPane.showMessageDialog(this, textArea, "Booking Confirmation", JOptionPane.INFORMATION_MESSAGE);

            nameField.setText("");
            trainNoBox.setSelectedIndex(0);
            trainNameField.setText("");
            dateField.setText("");
            sourceField.setText("");
            destField.setText("");

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}