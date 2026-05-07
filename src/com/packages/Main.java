package com.packages;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Login login = new Login();

        if (!login.authenticate()) {
            System.out.println("Exiting system...");
            return;
        }

        InventoryService service = new InventoryService();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n=== Inventory Menu ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search by Name");
            System.out.println("4. show expensive products");
            System.out.println("5. delete product");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: service.addProduct();
                break;
                case 2: service.viewProducts(); 
                break;
                case 3: service.searchByName();
                break;
                case 4: service. showExpensiveProducts();
                break;
                case 5: service.deleteProduct(); 
                break;
                case 6: System.out.println("Exiting..."); 
                break;
                default: System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }
}


