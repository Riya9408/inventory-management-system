package com.inventory;

import java.sql.*;
import java.util.Scanner;

public class Login {
    public static void loginUser() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");

                System.out.println("Login Successful ✅");
                System.out.println("Welcome " + role);

                if (role.equals("admin")) {
                    AdminMenu.show();
                } else {
                    InventoryMenu.show();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}