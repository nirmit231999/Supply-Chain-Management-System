package edu.neu.csye7374;

import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Supplier; // Needed for supplier lookup
import edu.neu.csye7374.util.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class InventoryPanel extends JPanel {

    // Existing fields for update stock
    private JTextField productIdField;
    private JTextField stockUpdateField;

    // New fields for creating product
    private JTextField newProductNameField;
    private JTextField newProductDescriptionField;
    private JTextField newProductStockField;
    private JTextField newProductSupplierIdField;

    private JTextArea outputArea;
    private JTextArea inventoryListArea;

    public InventoryPanel() {
        setLayout(new BorderLayout());

        // Main Panel for actions and inputs
        JPanel mainInputPanel = new JPanel(new GridLayout(2, 1)); // Two rows: one for create, one for update/view

        // --- Create Product Section ---
        JPanel createProductPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        createProductPanel.setBorder(BorderFactory.createTitledBorder("Create New Product"));

        createProductPanel.add(new JLabel("Product Name:"));
        newProductNameField = new JTextField();
        createProductPanel.add(newProductNameField);

        createProductPanel.add(new JLabel("Description:"));
        newProductDescriptionField = new JTextField();
        createProductPanel.add(newProductDescriptionField);

        createProductPanel.add(new JLabel("Initial Stock:"));
        newProductStockField = new JTextField();
        createProductPanel.add(newProductStockField);

        createProductPanel.add(new JLabel("Supplier ID (Optional):"));
        newProductSupplierIdField = new JTextField();
        createProductPanel.add(newProductSupplierIdField);

        JButton createProductButton = new JButton("Create Product");
        createProductPanel.add(createProductButton);
        createProductPanel.add(new JLabel("")); // Placeholder for layout

        mainInputPanel.add(createProductPanel);

        // --- Update Stock & View Inventory Section (Existing) ---
        JPanel updateViewPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        updateViewPanel.setBorder(BorderFactory.createTitledBorder("Update Stock / View Inventory"));

        updateViewPanel.add(new JLabel("Product ID:"));
        productIdField = new JTextField();
        updateViewPanel.add(productIdField);

        updateViewPanel.add(new JLabel("Stock Update Value:"));
        stockUpdateField = new JTextField();
        updateViewPanel.add(stockUpdateField);

        JButton updateStockButton = new JButton("Update Stock");
        updateViewPanel.add(updateStockButton);

        JButton viewInventoryButton = new JButton("View All Inventory");
        updateViewPanel.add(viewInventoryButton);

        mainInputPanel.add(updateViewPanel);

        add(mainInputPanel, BorderLayout.NORTH);

        // Output Area
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        add(outputScrollPane, BorderLayout.SOUTH);

        // Inventory List Display Area
        inventoryListArea = new JTextArea(15, 40);
        inventoryListArea.setEditable(false);
        JScrollPane inventoryListScrollPane = new JScrollPane(inventoryListArea);
        add(inventoryListScrollPane, BorderLayout.CENTER);


        // Action Listeners
        createProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createProductAction();
            }
        });

        updateStockButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateStockAction();
            }
        });

        viewInventoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllInventoryAction();
            }
        });
    }

    private void createProductAction() {
        String name = newProductNameField.getText();
        String description = newProductDescriptionField.getText();
        int stock = -1;
        int supplierId = -1;
        Supplier supplier = null;

        if (name.isEmpty() || description.isEmpty() || newProductStockField.getText().isEmpty()) {
            outputArea.append("Error: Product Name, Description, and Initial Stock are required.\n");
            return;
        }

        try {
            stock = Integer.parseInt(newProductStockField.getText());
            if (!newProductSupplierIdField.getText().isEmpty()) {
                supplierId = Integer.parseInt(newProductSupplierIdField.getText());
                supplier = SupplyChainManager.supplierRepository.findById(supplierId);
                if (supplier == null) {
                    outputArea.append("Error: Supplier with ID " + supplierId + " not found.\n");
                    return;
                }
            }
        } catch (NumberFormatException ex) {
            outputArea.append("Error: Initial Stock and Supplier ID (if provided) must be valid numbers.\n");
            return;
        }

        try {
            Inventory newProduct = new Inventory();
            newProduct.setName(name);
            newProduct.setDescription(description);
            newProduct.setStock(stock);
            newProduct.setSupplier(supplier); // Set null if no supplier or not found

            SupplyChainManager.inventoryService.addInventory(newProduct);
            outputArea.append("Product created successfully: " + newProduct.getName() + " (ID: " + newProduct.getId() + ")\n");
            // Clear fields after successful creation
            newProductNameField.setText("");
            newProductDescriptionField.setText("");
            newProductStockField.setText("");
            newProductSupplierIdField.setText("");
        } catch (Exception ex) {
            outputArea.append("An error occurred during product creation: " + ex.getMessage() + "\n");
            Logger.error("Error creating product from UI: " + ex.getMessage());
        }
    }

    private void updateStockAction() {
        int productId = -1;
        int stockValue = -1;
        try {
            productId = Integer.parseInt(productIdField.getText());
            stockValue = Integer.parseInt(stockUpdateField.getText());
        } catch (NumberFormatException ex) {
            outputArea.append("Error: Product ID and Stock Value must be valid numbers.\n");
            return;
        }

        try {
            SupplyChainManager.inventoryController.updateStock(productId, stockValue);
            outputArea.append("Stock updated for Product ID: " + productId + " to " + stockValue + "\n");
        } catch (Exception ex) {
            outputArea.append("An error occurred during stock update: " + ex.getMessage() + "\n");
            Logger.error("Error updating stock from UI: " + ex.getMessage());
        }
    }

    private void viewAllInventoryAction() {
        inventoryListArea.setText(""); // Clear previous list
        try {
            List<Inventory> allInventory = SupplyChainManager.inventoryService.getAllInventory();
            if (allInventory != null && !allInventory.isEmpty()) {
                inventoryListArea.append("========== INVENTORY LIST ==========\n");
                inventoryListArea.append(String.format("%-10s %-20s %-30s %-10s %-20s\n", "ID", "Name", "Description", "Stock", "Supplier"));
                inventoryListArea.append("---------------------------------------------------------------------------------------------------\n");
                for (Inventory item : allInventory) {
                    String supplierName = (item.getSupplier() != null) ? item.getSupplier().getName() : "N/A";
                    inventoryListArea.append(String.format("%-10d %-20s %-30s %-10d %-20s\n",
                            item.getId(), item.getName(), item.getDescription(), item.getStock(), supplierName));
                }
                inventoryListArea.append("===================================================================================================\n");
            } else {
                inventoryListArea.append("No inventory items found.\n");
            }
        } catch (Exception ex) {
            inventoryListArea.append("An error occurred while fetching inventory: " + ex.getMessage() + "\n");
            Logger.error("Error fetching all inventory from UI: " + ex.getMessage());
        }
    }
}