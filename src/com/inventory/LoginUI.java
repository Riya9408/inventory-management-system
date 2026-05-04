package com.inventory;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginUI extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginUI() {
        setTitle("Inventory Management System");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Login");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 🔥 ADD LABELS
        JLabel userLabel = new JLabel("Username");
        userLabel.setForeground(Color.WHITE);

        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(Color.WHITE);

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        usernameField.setMaximumSize(new Dimension(250, 30));
        passwordField.setMaximumSize(new Dimension(250, 30));

        // 🔥 FIX TEXT COLOR
        usernameField.setForeground(Color.BLACK);
        passwordField.setForeground(Color.BLACK);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        styleButton(loginBtn);
        styleButton(registerBtn);

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> new RegisterUI());

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(15));

        panel.add(userLabel);          // ✅ visible now
        panel.add(usernameField);

        panel.add(Box.createVerticalStrut(10));

        panel.add(passLabel);          // ✅ visible now
        panel.add(passwordField);

        panel.add(Box.createVerticalStrut(20));
        panel.add(loginBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(registerBtn);
        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(200, 35));
    }

    public void login() {
        try {
            Connection con = DBConnection.getConnection();

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");

                JOptionPane.showMessageDialog(this, "Login Successful");

                if (role.equals("admin")) {
                    new AdminUI();
                } else {
                    new InventoryUI();
                }

                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}