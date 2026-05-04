package com.inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;   // ✅ make sure this is added
import java.util.Scanner;

public class RawMaterial {

    // ✅ STEP 1: Add Material
    public static void addMaterial() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Material Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Ordering Cost: ");
            double orderingCost = sc.nextDouble();

            System.out.print("Enter Carrying Cost: ");
            double carryingCost = sc.nextDouble();

            System.out.print("Enter Shortage Cost: ");
            double shortageCost = sc.nextDouble();

            System.out.print("Enter Demand: ");
            double demand = sc.nextDouble();

            String query = "INSERT INTO raw_materials(name, ordering_cost, carrying_cost, shortage_cost, demand) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setDouble(2, orderingCost);
            pst.setDouble(3, carryingCost);
            pst.setDouble(4, shortageCost);
            pst.setDouble(5, demand);

            pst.executeUpdate();

            System.out.println("Material Added Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ STEP 2: View Materials (ADD HERE 👇)
    public static void viewMaterials() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM raw_materials";
            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Raw Materials ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Ordering Cost: " + rs.getDouble("ordering_cost"));
                System.out.println("Carrying Cost: " + rs.getDouble("carrying_cost"));
                System.out.println("Shortage Cost: " + rs.getDouble("shortage_cost"));
                System.out.println("Demand: " + rs.getDouble("demand"));
                System.out.println("------------------------");
            }

            boolean found = false;

            while (rs.next()) {
                found = true;
                // print data
            }

            if (!found) {
                System.out.println("No materials found ❌");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}