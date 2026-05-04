package com.inventory;

import javax.swing.*;
import java.awt.*;

public class AdminUI extends JFrame {

    JTextField searchField;

    public AdminUI() {
        setTitle("Admin Dashboard");
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(40, 40, 40));

        // 🔍 SEARCH PANEL
        JPanel topPanel = new JPanel();
        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");

        searchBtn.addActionListener(e -> searchMaterial());

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchBtn);

        // 🔘 CENTER BUTTONS
        JPanel centerPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setBackground(new Color(40, 40, 40));

        addButton(centerPanel, "Add Material", () -> addMaterialUI());
        addButton(centerPanel, "View Materials", () -> viewMaterialsUI());
        addButton(centerPanel, "Add Stock", () -> InventoryService.addStockUI());
        addButton(centerPanel, "View Stock", () -> InventoryService.viewStockUI());
        addButton(centerPanel, "Issue Material", () -> InventoryService.issueMaterialUI());
        addButton(centerPanel, "EOQ", () -> InventoryService.calculateEOQUI());
        addButton(centerPanel, "FOQ", () -> InventoryService.calculateFOQUI());
        addButton(centerPanel, "VED", () -> InventoryService.vedAnalysisUI());
        addButton(centerPanel, "Report", () -> ReportService.generateReport());
        addButton(centerPanel, "Documents", () -> InventoryService.generateDocumentsUI());

        // 🚪 LOGOUT BUTTON
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(logoutBtn, BorderLayout.SOUTH);

        add(mainPanel);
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

    // 🔍 SEARCH
    private void searchMaterial() {
        try {
            String name = searchField.getText();

            var con = DBConnection.getConnection();
            var pst = con.prepareStatement("SELECT * FROM raw_materials WHERE name LIKE ?");
            pst.setString(1, "%" + name + "%");

            var rs = pst.executeQuery();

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

    // 🔥 (reuse your existing methods)
    private void addMaterialUI() {
        try {
            String name = JOptionPane.showInputDialog("Enter Material Name:");
            double oc = Double.parseDouble(JOptionPane.showInputDialog("Ordering Cost:"));
            double cc = Double.parseDouble(JOptionPane.showInputDialog("Carrying Cost:"));
            double sc = Double.parseDouble(JOptionPane.showInputDialog("Shortage Cost:"));
            double demand = Double.parseDouble(JOptionPane.showInputDialog("Demand:"));

            // 🔥 Hibernate method
            InventoryService.addMaterialHibernate(name, oc, cc, sc, demand);

            JOptionPane.showMessageDialog(this, "Material Added Successfully ✅");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input ❌");
        }
    }

    private void viewMaterialsUI() {
        new InventoryUI(); // reuse table view
    }
}