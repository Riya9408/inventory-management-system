package com.inventory;

import java.util.Scanner;

public class AdminMenu {
    public static void show() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Material");
            System.out.println("2. View Materials");
            System.out.println("3. View Stock");  
            System.out.println("4. Calculate EOQ");
            System.out.println("5. Calculate FOQ");
            System.out.println("6. VED Analysis");
            System.out.println("7. Generate Report");     // NEW
            System.out.println("8. Generate Documents");  // NEW
            System.out.println("9. Logout");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    RawMaterial.addMaterial();
                    break;
                case 2:
                    RawMaterial.viewMaterials();
                    break;
                case 3:
                    InventoryService.viewStock();
                    break;
                case 4:
                    InventoryService.calculateEOQ();
                    break;
                case 5:
                    InventoryService.calculateFOQ();
                    break;
                case 6:
                    InventoryService.vedAnalysis();
                    break;
                case 7:
                    ReportService.generateReport();
                    break;
                case 8:
                    InventoryService.generateDocuments();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}