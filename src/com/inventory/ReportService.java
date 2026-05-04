package com.inventory;

import java.sql.*;
import javax.swing.*;

public class ReportService {

    public static void generateReport() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT r.name, IFNULL(i.quantity, 0) AS quantity, r.ordering_cost " +
                           "FROM raw_materials r " +
                           "LEFT JOIN inventory i ON r.id = i.material_id";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            StringBuilder data = new StringBuilder();
            data.append("--- INVENTORY REPORT ---\n\n");

            while (rs.next()) {
                data.append("Material: ").append(rs.getString("name")).append("\n");
                data.append("Stock: ").append(rs.getInt("quantity")).append("\n");
                data.append("Ordering Cost: ").append(rs.getDouble("ordering_cost")).append("\n");
                data.append("---------------------------\n");
            }

            JTextArea textArea = new JTextArea(data.toString());
            textArea.setEditable(false);

            JOptionPane.showMessageDialog(null, new JScrollPane(textArea));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}