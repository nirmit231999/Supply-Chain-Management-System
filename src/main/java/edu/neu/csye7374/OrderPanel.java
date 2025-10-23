package edu.neu.csye7374;

import edu.neu.csye7374.controller.OrderController;
import edu.neu.csye7374.enums.PaymentMethod;
import edu.neu.csye7374.enums.ShippingMethod;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger; // Assuming Logger is used for output

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class OrderPanel extends JPanel {

    private JTextField customerNameField;
    private JTextField productId1Field;
    private JTextField quantity1Field;
    private JTextField productId2Field;
    private JTextField quantity2Field;
    private JComboBox<PaymentMethod> paymentMethodComboBox; // Changed to enum
    private JComboBox<ShippingMethod> shippingMethodComboBox; // Changed to enum
    private JTextArea outputArea;
    private JLabel availableProductsLabel; // New label to display product IDs

    public OrderPanel() {
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Create New Order"));

        inputPanel.add(new JLabel("Customer Name:"));
        customerNameField = new JTextField();
        inputPanel.add(customerNameField);

        inputPanel.add(new JLabel("Product ID 1:"));
        productId1Field = new JTextField();
        inputPanel.add(productId1Field);

        inputPanel.add(new JLabel("Quantity 1:"));
        quantity1Field = new JTextField();
        inputPanel.add(quantity1Field);

        inputPanel.add(new JLabel("Product ID 2 (Optional):"));
        productId2Field = new JTextField();
        inputPanel.add(productId2Field);

        inputPanel.add(new JLabel("Quantity 2 (Optional):"));
        quantity2Field = new JTextField();
        inputPanel.add(quantity2Field);

        inputPanel.add(new JLabel("Payment Method:"));
        paymentMethodComboBox = new JComboBox<>(PaymentMethod.values()); // Use enum values
        inputPanel.add(paymentMethodComboBox);

        inputPanel.add(new JLabel("Shipping Method:"));
        shippingMethodComboBox = new JComboBox<>(ShippingMethod.values()); // Use enum values
        inputPanel.add(shippingMethodComboBox);

        JButton createOrderButton = new JButton("Create Order");
        inputPanel.add(createOrderButton);

        // Add label for available products
        availableProductsLabel = new JLabel("Available Product IDs: (Laptop: " + SupplyChainManager.laptopId + ", Keyboard: " + SupplyChainManager.keyboardId + ", Monitor: " + SupplyChainManager.monitorId + ")");
        inputPanel.add(availableProductsLabel); // Add to input panel
        inputPanel.add(new JLabel("")); // Placeholder for layout

        add(inputPanel, BorderLayout.NORTH);

        // Output Area
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // Action Listener for Create Order Button
        createOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createOrderAction(); // Renamed to avoid conflict with private method
            }
        });
    }

    private void createOrderAction() {
        String customerName = customerNameField.getText();
        int pId1 = -1, q1 = -1, pId2 = -1, q2 = -1;

        try {
            pId1 = Integer.parseInt(productId1Field.getText());
            q1 = Integer.parseInt(quantity1Field.getText());
            if (!productId2Field.getText().isEmpty()) {
                pId2 = Integer.parseInt(productId2Field.getText());
                q2 = Integer.parseInt(quantity2Field.getText());
            }
        } catch (NumberFormatException ex) {
            outputArea.append("Error: Product ID and Quantity must be valid numbers.\n");
            return;
        }

        PaymentMethod paymentMethod = (PaymentMethod) paymentMethodComboBox.getSelectedItem();
        ShippingMethod shippingMethod = (ShippingMethod) shippingMethodComboBox.getSelectedItem();

        // Retrieve Inventory items
        // Use static inventoryService from SupplyChainManager
        Inventory i1 = SupplyChainManager.inventoryService.getItem(pId1);
        Inventory i2 = null;
        if (pId2 != -1) {
            i2 = SupplyChainManager.inventoryService.getItem(pId2);
        }

        if (i1 == null) {
            outputArea.append("Error: Product 1 with ID " + pId1 + " not found.\n");
            return;
        }
        if (pId2 != -1 && i2 == null) {
            outputArea.append("Error: Product 2 with ID " + pId2 + " not found.\n");
            return;
        }

        try {
            // Call the createOrder method from OrderController
            // Use static orderController from SupplyChainManager
            Order createdOrder = SupplyChainManager.orderController.createOrder(customerName, i1, i2, q1, q2, paymentMethod, shippingMethod);

            if (createdOrder != null) {
                outputArea.append("Order created successfully! Order ID: " + createdOrder.getId() + "\n");
                outputArea.append("Total Cost: " + createdOrder.getTotalCost() + "\n");
                outputArea.append("Status: " + createdOrder.getState() + "\n");
            } else {
                outputArea.append("Failed to create order. Check logs for details.\n");
            }
        } catch (Exception ex) {
            outputArea.append("An error occurred during order creation: " + ex.getMessage() + "\n");
            Logger.error("Error creating order from UI: " + ex.getMessage() + " - Stack Trace: " + ex.toString());
        }
        outputArea.append("-----------------------------------\n");
    }
}
