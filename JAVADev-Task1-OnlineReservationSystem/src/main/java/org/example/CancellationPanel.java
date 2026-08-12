package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;


public class CancellationPanel extends JPanel{
    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton fetchBtn, cancelBtn;


    public CancellationPanel(){
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Enter PNR Number: "));
        pnrField = new JTextField(15);
        topPanel.add(pnrField);
        fetchBtn = new JButton("Fetch Details");
        topPanel.add(fetchBtn);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setBorder(BorderFactory.createTitledBorder("Booking Details"));

        cancelBtn = new JButton("Confirm Cancellation");
        cancelBtn.setEnabled(false);
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(cancelBtn);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(detailsArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        fetchBtn.addActionListener(e -> fetchBooking());
        cancelBtn.addActionListener(e -> cancelTicket());
    }


    private void fetchBooking(){
        String pnr = pnrField.getText().trim();
        if (pnr.isEmpty()) return;

        String query = "SELECT * FROM reservations WHERE pnr = ?";
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, pnr);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String info = String.format("Passenger Name: %s\nTrain No: %s\nClass: %s\nDate: %s\nFrom: %s\nTo: %s",
                        rs.getString("passenger_name"), rs.getString("train_no"), rs.getString("class_type"),
                        rs.getString("journey_date"), rs.getString("source"), rs.getString("destination"));
                detailsArea.setText(info);
                cancelBtn.setEnabled(true);
            } else {
                detailsArea.setText("No booking found for PNR: " + pnr);
                cancelBtn.setEnabled(false);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void cancelTicket() {
        String pnr = pnrField.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel booking for PNR: " + pnr + "?",
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM reservations WHERE pnr = ?";
            try (Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
                 PreparedStatement pstmt = conn.prepareStatement(query)) {

                pstmt.setString(1, pnr);
                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Ticket Cancelled Successfully.");
                pnrField.setText("");
                detailsArea.setText("");
                cancelBtn.setEnabled(false);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

}
