package com.packages;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainGUI {

    private static InventoryServiceGUI service = new InventoryServiceGUI();
    private static JTextArea displayArea = new JTextArea();

    public static void main(String[] args) {

        // ---------- Login ----------
        JFrame loginParent = new JFrame();

        if (!LoginGUI.authenticate(loginParent)) {
            JOptionPane.showMessageDialog(loginParent, "Exiting system...");
            System.exit(0);
        }

        // ---------- Main Frame ----------
        JFrame frame = new JFrame("Inventory Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));

        JButton addBtn = new JButton("Add Product");
        JButton viewBtn = new JButton("View Products");
        JButton searchBtn = new JButton("Search by Name");
        JButton deleteBtn = new JButton("Delete Product");
        JButton exitBtn = new JButton("Exit");

        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(exitBtn);

        // Display Area
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        frame.add(buttonPanel, BorderLayout.WEST);
        frame.add(scrollPane, BorderLayout.CENTER);

        // ---------- Action Listeners ----------

        // Add Product
        addBtn.addActionListener(e -> {
            try {
                String idStr = JOptionPane.showInputDialog(frame, "Enter Product ID:");
                if (idStr == null) return; // Cancel pressed
                int id = Integer.parseInt(idStr);

                String name = JOptionPane.showInputDialog(frame, "Enter Product Name:");
                if (name == null) return;

                String qtyStr = JOptionPane.showInputDialog(frame, "Enter Quantity:");
                if (qtyStr == null) return;
                int qty = Integer.parseInt(qtyStr);

                String priceStr = JOptionPane.showInputDialog(frame, "Enter Price:");
                if (priceStr == null) return;
                double price = Double.parseDouble(priceStr);

                service.addProduct(id, name, qty, price);
                JOptionPane.showMessageDialog(frame, "Product Added Successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid number input!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        // View Products
        viewBtn.addActionListener(e -> {
            displayArea.setText("");
            List<Product> products = service.viewProducts();
            if (products.isEmpty()) {
                displayArea.append("No products available.\n");
            } else {
                for (Product p : products) {
                    displayArea.append(p.toString() + "\n");
                }
            }
        });

        // Search Product
        searchBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(frame, "Enter Product Name to Search:");
            if (name == null) return;
            displayArea.setText("");
            List<Product> results = service.searchByName(name);
            if (results.isEmpty()) {
                displayArea.append("No products found with name: " + name + "\n");
            } else {
                for (Product p : results) {
                    displayArea.append(p.toString() + "\n");
                }
            }
        });

        // Delete Product
        deleteBtn.addActionListener(e -> {
            try {
                String idStr = JOptionPane.showInputDialog(frame, "Enter Product ID to Delete:");
                if (idStr == null) return;
                int id = Integer.parseInt(idStr);
                service.deleteProduct(id);
                JOptionPane.showMessageDialog(frame, "Product Deleted Successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid number input!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        // Exit
        exitBtn.addActionListener(e -> System.exit(0));

        // ---------- Show GUI ----------
        frame.setVisible(true);
    }
}
