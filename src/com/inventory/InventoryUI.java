package com.inventory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class InventoryUI extends JFrame {

    JTextField searchField;

    public InventoryUI() {
        setTitle("Inventory Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(40, 40, 40));

        // 🔍 TOP PANEL (SEARCH)
        JPanel topPanel = new JPanel();
        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");

        searchBtn.addActionListener(e -> searchMaterial());

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchBtn);

        // 🔘 CENTER BUTTONS
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 15, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setBackground(new Color(40, 40, 40));

        addButton(centerPanel, "View Materials", () -> viewMaterialsUI());
        addButton(centerPanel, "Issue Material", () -> InventoryService.issueMaterialUI());

        // 🚪 LOGOUT BUTTON
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(logoutBtn, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void addButton(JPanel panel, String text, Runnable action) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.addActionListener(e -> action.run());
        panel.add(btn);
    }

    // 🔥 TABLE VIEW
    private void viewMaterialsUI() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM raw_materials";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            String[] columns = {
                "ID", "Name", "Ordering Cost", "Carrying Cost", "Shortage Cost", "Demand"
            };

            DefaultTableModel model = new DefaultTableModel(columns, 0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("ordering_cost"),
                    rs.getDouble("carrying_cost"),
                    rs.getDouble("shortage_cost"),
                    rs.getDouble("demand")
                };
                model.addRow(row);
            }

            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);

            JFrame frame = new JFrame("Materials Table");
            frame.setSize(700, 400);
            frame.add(scrollPane);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔍 SEARCH FUNCTION
    private void searchMaterial() {
        try {
            String name = searchField.getText();

            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM raw_materials WHERE name LIKE ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "%" + name + "%");

            ResultSet rs = pst.executeQuery();

            StringBuilder data = new StringBuilder();

            while (rs.next()) {
                data.append("ID: ").append(rs.getInt("id"))
                    .append(" | ").append(rs.getString("name"))
                    .append("\n");
            }

            JOptionPane.showMessageDialog(this, data.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}