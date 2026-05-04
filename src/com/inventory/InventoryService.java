package com.inventory;

import java.sql.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import javax.swing.*;

public class InventoryService {

    // 🔥 ISSUE MATERIAL (UI)
	public static void issueMaterialUI() {
	    try {
	        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Material ID:"));
	        int qty = Integer.parseInt(JOptionPane.showInputDialog("Enter Quantity to Issue:"));

	        Connection con = DBConnection.getConnection();

	        String check = "SELECT quantity FROM inventory WHERE material_id=?";
	        PreparedStatement pst = con.prepareStatement(check);
	        pst.setInt(1, id);

	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            int current = rs.getInt("quantity");

	            if (current >= qty) {
	                int newStock = current - qty;

	                String update = "UPDATE inventory SET quantity=? WHERE material_id=?";
	                PreparedStatement up = con.prepareStatement(update);
	                up.setInt(1, newStock);
	                up.setInt(2, id);
	                up.executeUpdate();

	                JOptionPane.showMessageDialog(null,
	                        "Stock Issued ✅\nRemaining: " + newStock);

	            } else {
	                JOptionPane.showMessageDialog(null, "Not enough stock ❌");
	            }

	        } else {
	            JOptionPane.showMessageDialog(null, "Material not found ❌");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
    // 🔥 VIEW STOCK (UI)
    public static void viewStockUI() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT r.name, IFNULL(i.quantity, 0) AS quantity " +
                           "FROM raw_materials r " +
                           "LEFT JOIN inventory i ON r.id = i.material_id";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            StringBuilder data = new StringBuilder();
            data.append("--- STOCK DETAILS ---\n\n");

            while (rs.next()) {
                data.append("Material: ").append(rs.getString("name")).append("\n");
                data.append("Stock: ").append(rs.getInt("quantity")).append("\n");
                data.append("---------------------\n");
            }

            JOptionPane.showMessageDialog(null, data.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void addStockUI() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Material ID:"));
            int qty = Integer.parseInt(JOptionPane.showInputDialog("Enter Quantity to Add:"));

            Connection con = DBConnection.getConnection();

            // check if already exists
            String check = "SELECT * FROM inventory WHERE material_id=?";
            PreparedStatement pst = con.prepareStatement(check);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int current = rs.getInt("quantity");

                String update = "UPDATE inventory SET quantity=? WHERE material_id=?";
                PreparedStatement up = con.prepareStatement(update);
                up.setInt(1, current + qty);
                up.setInt(2, id);
                up.executeUpdate();

            } else {
                String insert = "INSERT INTO inventory(material_id, quantity) VALUES (?, ?)";
                PreparedStatement ins = con.prepareStatement(insert);
                ins.setInt(1, id);
                ins.setInt(2, qty);
                ins.executeUpdate();
            }

            JOptionPane.showMessageDialog(null, "Stock Updated ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    // 🔥 EOQ (UI)
    public static void calculateEOQUI() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Material ID:"));

            Connection con = DBConnection.getConnection();
            String query = "SELECT demand, ordering_cost, carrying_cost FROM raw_materials WHERE id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                double d = rs.getDouble("demand");
                double s = rs.getDouble("ordering_cost");
                double h = rs.getDouble("carrying_cost");

                double eoq = Math.sqrt((2 * d * s) / h);

                JOptionPane.showMessageDialog(null, "EOQ = " + eoq);
            } else {
                JOptionPane.showMessageDialog(null, "Material not found ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 FOQ (UI)
    public static void calculateFOQUI() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Material ID:"));
            int qty = Integer.parseInt(JOptionPane.showInputDialog("Enter Fixed Quantity:"));

            JOptionPane.showMessageDialog(null, "FOQ for Material ID " + id + " = " + qty);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 VED (UI)
    public static void vedAnalysisUI() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT id, name, ordering_cost FROM raw_materials";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            StringBuilder data = new StringBuilder();
            data.append("--- VED ANALYSIS ---\n\n");

            while (rs.next()) {
                double cost = rs.getDouble("ordering_cost");
                String category;

                if (cost > 1000) category = "VITAL";
                else if (cost > 500) category = "ESSENTIAL";
                else category = "DESIRABLE";

                data.append("ID: ").append(rs.getInt("id"))
                    .append(" | ").append(rs.getString("name"))
                    .append(" | ").append(category)
                    .append("\n");
            }

            JOptionPane.showMessageDialog(null, data.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 DOCUMENTS (UI)
    public static void generateDocumentsUI() {
        try {
            String name = JOptionPane.showInputDialog("Enter Material Name:");
            int qty = Integer.parseInt(JOptionPane.showInputDialog("Enter Quantity:"));

            StringBuilder doc = new StringBuilder();

            doc.append("--- DELIVERY CHALLAN ---\n");
            doc.append("Material: ").append(name).append("\n");
            doc.append("Quantity: ").append(qty).append("\n\n");

            doc.append("--- INVOICE ---\n");
            doc.append("Amount: ").append(qty * 100).append("\n\n");

            doc.append("--- GRN ---\nReceived Successfully");

            JOptionPane.showMessageDialog(null, doc.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void addMaterialHibernate(String name, double oc, double cc, double sc, double demand) {
        try {
            Session session = HibernateUtil.getFactory().openSession();
            Transaction tx = session.beginTransaction();

            RawMaterialEntity m = new RawMaterialEntity();
            m.setName(name);
            m.setOrdering_cost(oc);
            m.setCarrying_cost(cc);
            m.setShortage_cost(sc);
            m.setDemand(demand);

            session.save(m);

            tx.commit();
            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}