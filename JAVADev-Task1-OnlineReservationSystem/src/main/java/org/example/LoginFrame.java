package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.*;



public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame(){
        setTitle("Login - Reservation System");
        setSize(250, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        JButton loginBtn = new JButton("Login");
        add(new JLabel());
        add(loginBtn);

        loginBtn.addActionListener(e -> authenticateUser());
    }

    private void authenticateUser(){
        String username = userField.getText();
        String password = new String(passField.getPassword());

        String query = "SELECT * FROM users WHERE username = ? AND password = ?";

        try(Connection conn = DriverManager.getConnection(DatabaseConfig.DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()){
                JOptionPane.showMessageDialog(this, "Login Successful!");
                this.dispose();
                new MainDashboard().setVisible(true);
            }else{
                JOptionPane.showMessageDialog(this, "Invalid Credentials. Access Denied.", "Error", JOptionPane.ERROR_MESSAGE);
            }


        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
