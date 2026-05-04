package com.inventory;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterUI extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JComboBox<String> roleBox;

    public RegisterUI() {
        setTitle("Register");
        setSize(400, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        panel.add(new JLabel("Role:"));
        roleBox = new JComboBox<>(new String[]{"admin", "inventory"});
        panel.add(roleBox);

        JButton registerBtn = new JButton("Register");
        panel.add(registerBtn);

        add(panel);

        registerBtn.addActionListener(e -> register());

        setVisible(true);
    }

    public void register() {
        try {
            Connection con = DBConnection.getConnection();

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String role = roleBox.getSelectedItem().toString();

            // Check duplicate
            String checkQuery = "SELECT * FROM users WHERE username=?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setString(1, username);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists ❌");
                return;
            }

            String query = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, role);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registered Successfully ✅");
            dispose();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}