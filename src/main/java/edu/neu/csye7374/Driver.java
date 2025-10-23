package edu.neu.csye7374;

import javax.swing.SwingUtilities;

/**
 * 
 * @author Group 9
 * 
 */

public class Driver {
	public static void main(String[] args) {
		System.out.println("============Main Execution Start===================\n\n");

         // Initialize sample data before launching the UI
        SupplyChainManager.initializeSampleData();

        // Launch the Swing UI
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });

        // Original demo call (will be removed or adapted later)
        // SupplyChainManager.demo();
		 
		System.out.println("\n\n============Main Execution End===================");
	}

}
