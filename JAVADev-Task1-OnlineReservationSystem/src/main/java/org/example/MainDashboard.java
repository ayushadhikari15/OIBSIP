package org.example;

import javax.swing.*;

public class MainDashboard extends JFrame {
    public MainDashboard(){
        setTitle("Train Reservation System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Book Ticket", new ReservationPanel());
        tabbedPane.addTab("Cancel Ticket", new CancellationPanel());

        add(tabbedPane);
    }
}
