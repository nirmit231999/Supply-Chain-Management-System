package edu.neu.csye7374;

import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.util.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SupplierPanel extends JPanel {

    private JTextField supplierNameField;
    private JTextField supplierLocationField;
    private JTextField supplierContactField;
    private JComboBox<String> supplierTypeComboBox;
    private JTextField supplierIdField; // For displaying details
    private JTextArea outputArea;
    private JTextArea supplierListArea;

    public SupplierPanel() {
        setLayout(new BorderLayout());

        // Input and Action Panel
        JPanel actionPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        actionPanel.setBorder(BorderFactory.createTitledBorder("Supplier Actions"));

        actionPanel.add(new JLabel("Supplier Name:"));
        supplierNameField = new JTextField();
        actionPanel.add(supplierNameField);

        actionPanel.add(new JLabel("Location:"));
        supplierLocationField = new JTextField();
        actionPanel.add(supplierLocationField);

        actionPanel.add(new JLabel("Contact Info:"));
        supplierContactField = new JTextField();
        actionPanel.add(supplierContactField);

        actionPanel.add(new JLabel("Supplier Type:"));
        supplierTypeComboBox = new JComboBox<>(new String[]{"Local", "International"});
        actionPanel.add(supplierTypeComboBox);

        JButton createSupplierButton = new JButton("Create Supplier");
        actionPanel.add(createSupplierButton);

        actionPanel.add(new JLabel("Supplier ID for Details:"));
        supplierIdField = new JTextField();
        actionPanel.add(supplierIdField);

        JButton viewSupplierDetailsButton = new JButton("View Details");
        actionPanel.add(viewSupplierDetailsButton);

        JButton viewAllSuppliersButton = new JButton("View All Suppliers");
        actionPanel.add(viewAllSuppliersButton);

        add(actionPanel, BorderLayout.NORTH);

        // Output Area
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        add(outputScrollPane, BorderLayout.SOUTH);

        // Supplier List Display Area
        supplierListArea = new JTextArea(15, 40);
        supplierListArea.setEditable(false);
        JScrollPane supplierListScrollPane = new JScrollPane(supplierListArea);
        add(supplierListScrollPane, BorderLayout.CENTER);


        // Action Listeners
        createSupplierButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createSupplierAction();
            }
        });

        viewSupplierDetailsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewSupplierDetailsAction();
            }
        });

        viewAllSuppliersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllSuppliersAction();
            }
        });
    }

    private void createSupplierAction() {
        String name = supplierNameField.getText();
        String location = supplierLocationField.getText();
        String contact = supplierContactField.getText();
        String type = (String) supplierTypeComboBox.getSelectedItem();

        if (name.isEmpty() || location.isEmpty() || contact.isEmpty()) {
            outputArea.append("Error: All fields must be filled to create a supplier.\n");
            return;
        }

        try {
            if ("Local".equals(type)) {
                SupplyChainManager.supplierController.createLocalSupplier(name, location, contact);
                outputArea.append("Local Supplier created: " + name + "\n");
            } else {
                SupplyChainManager.supplierController.createInternationalSupplier(name, location, contact);
                outputArea.append("International Supplier created: " + name + "\n");
            }
        } catch (Exception ex) {
            outputArea.append("An error occurred during supplier creation: " + ex.getMessage() + "\n");
            Logger.error("Error creating supplier from UI: " + ex.getMessage());
        }
    }

    private void viewSupplierDetailsAction() {
        int supplierId = -1;
        try {
            supplierId = Integer.parseInt(supplierIdField.getText());
        } catch (NumberFormatException ex) {
            outputArea.append("Error: Supplier ID must be a valid number.\n");
            return;
        }

        try {
            // The displaySupplierDetails method in SupplierController prints to console.
            // To display in UI, we need to modify SupplierController or SupplierService
            // to return the Supplier object. For now, I'll just call the existing method
            // and rely on its console output, or if it returns a Supplier, I'll use that.
            // Let's check SupplierController.displaySupplierDetails first.
            // Assuming it prints to console, I'll just log that it was called.
            // If it returns a Supplier, I'll display its details.

            // After checking SupplierController, displaySupplierDetails is void.
            // So, I'll just call it and rely on console output for now, or modify it later.
            // For a basic UI, I'll just indicate that the action was performed.
            SupplyChainManager.supplierController.displaySupplierDetails(supplierId);
            outputArea.append("Attempted to display details for Supplier ID: " + supplierId + ". Check console for full details.\n");
            // A better approach would be to have a method in SupplierService that returns Supplier by ID.
            Supplier supplier = SupplyChainManager.supplierRepository.findById(supplierId); // Directly access repository for now
            if (supplier != null) {
                outputArea.append("Supplier Details:\n");
                outputArea.append("  ID: " + supplier.getId() + "\n");
                outputArea.append("  Name: " + supplier.getName() + "\n");
                outputArea.append("  Location: " + supplier.getLocation() + "\n");
                outputArea.append("  Contact: " + supplier.getContactInfo() + "\n");
            } else {
                outputArea.append("Supplier with ID " + supplierId + " not found.\n");
            }

        } catch (Exception ex) {
            outputArea.append("An error occurred during viewing supplier details: " + ex.getMessage() + "\n");
            Logger.error("Error viewing supplier details from UI: " + ex.getMessage());
        }
    }

    private void viewAllSuppliersAction() {
        supplierListArea.setText(""); // Clear previous list
        try {
            List<Supplier> allSuppliers = SupplyChainManager.supplierRepository.getAllSuppliers(); // Directly access repository for now
            if (allSuppliers != null && !allSuppliers.isEmpty()) {
                supplierListArea.append("========== SUPPLIER LIST ==========\n");
                supplierListArea.append(String.format("%-10s %-20s %-20s %-20s\n", "ID", "Name", "Location", "Contact Info"));
                supplierListArea.append("-------------------------------------------------------------------\n");
                for (Supplier supplier : allSuppliers) {
                    supplierListArea.append(String.format("%-10d %-20s %-20s %-20s\n",
                            supplier.getId(), supplier.getName(), supplier.getLocation(), supplier.getContactInfo()));
                }
                supplierListArea.append("===================================================================\n");
            } else {
                supplierListArea.append("No suppliers found.\n");
            }
        } catch (Exception ex) {
            supplierListArea.append("An error occurred while fetching suppliers: " + ex.getMessage() + "\n");
            Logger.error("Error fetching all suppliers from UI: " + ex.getMessage());
        }
    }
}
