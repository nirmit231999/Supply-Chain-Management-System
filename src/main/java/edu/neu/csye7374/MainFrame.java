package edu.neu.csye7374;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Supply Chain Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Create a tabbed pane to hold different modules
        JTabbedPane tabbedPane = new JTabbedPane();

        // Add OrderPanel (Create Order)
        tabbedPane.addTab("Create Order", new OrderPanel());

        // Add ViewOrdersPanel
        tabbedPane.addTab("View Orders", new ViewOrdersPanel());

        // Add InventoryPanel
        tabbedPane.addTab("Inventory", new InventoryPanel());

        // Add SupplierPanel
        tabbedPane.addTab("Suppliers", new SupplierPanel());

        add(tabbedPane);
    }
}
