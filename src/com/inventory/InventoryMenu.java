package com.inventory;

import java.util.Scanner;

public class InventoryMenu {
    public static void show() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- INVENTORY MENU ---");
            System.out.println("1. View Materials");
            System.out.println("2. Issue Material");   // ✅ NEW OPTION
            System.out.println("3. Logout");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    RawMaterial.viewMaterials();
                    break;
                case 2:
                    InventoryService.issueMaterial();   // ✅ CALL METHOD
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}