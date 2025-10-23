package edu.neu.csye7374;

import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.util.Logger;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewOrdersPanel extends JPanel {

    private JTable orderTable;
    private DefaultTableModel tableModel;
    private JTextArea outputArea;
    private JButton refreshButton;

    // New UI elements for advancing order status
    private JTextField orderIdToAdvanceField;
    private JButton advanceStatusButton;

    public ViewOrdersPanel() {
        setLayout(new BorderLayout());

        // Control Panel (now includes advance status controls)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        refreshButton = new JButton("Refresh Orders");
        controlPanel.add(refreshButton);

        controlPanel.add(new JLabel("  Order ID to Advance:"));
        orderIdToAdvanceField = new JTextField(5); // 5 columns wide
        controlPanel.add(orderIdToAdvanceField);

        advanceStatusButton = new JButton("Advance Status");
        controlPanel.add(advanceStatusButton);

        add(controlPanel, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"Order ID", "Customer", "Status", "Total Cost", "Shipping Method", "Created At"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make cells non-editable
            }
        };
        orderTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(orderTable);
        add(scrollPane, BorderLayout.CENTER);

        // Output Area
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        add(outputScrollPane, BorderLayout.SOUTH);

        // Action Listeners
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadOrders();
            }
        });

        advanceStatusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                advanceOrderStatusAction();
            }
        });

        // Load orders initially
        loadOrders();
    }

    private void loadOrders() {
        tableModel.setRowCount(0); // Clear existing data
        outputArea.setText(""); // Clear output area

        try {
            List<Order> orders = SupplyChainManager.orderService.getAllOrders();
            if (orders != null && !orders.isEmpty()) {
                for (Order order : orders) {
                    Object[] rowData = {
                            order.getId(),
                            order.getCustomerName(),
                            order.getState(),
                            order.getTotalCost(),
                            order.getShippingMethod(),
                            order.getCreatedAt()
                    };
                    tableModel.addRow(rowData);
                }
                outputArea.append("Orders loaded successfully.\n");
            } else {
                outputArea.append("No orders found.\n");
            }
        } catch (Exception ex) {
            outputArea.append("Error loading orders: " + ex.getMessage() + "\n");
            Logger.error("Error loading orders from UI: " + ex.getMessage() + " - Stack Trace: " + ex.toString());
        }
    }

    private void advanceOrderStatusAction() {
        int orderId = -1;
        try {
            orderId = Integer.parseInt(orderIdToAdvanceField.getText());
        } catch (NumberFormatException ex) {
            outputArea.append("Error: Order ID must be a valid number.\n");
            return;
        }

        try {
            SupplyChainManager.orderService.advanceOrderState(orderId);
            outputArea.append("Attempted to advance status for Order ID: " + orderId + "\n");
            loadOrders(); // Refresh the table to show updated status
        } catch (Exception ex) {
            outputArea.append("An error occurred while advancing order status: " + ex.getMessage() + "\n");
            Logger.error("Error advancing order status from UI: " + ex.getMessage() + " - Stack Trace: " + ex.toString());
        }
    }
}