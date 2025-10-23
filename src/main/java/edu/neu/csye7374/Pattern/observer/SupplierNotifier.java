package edu.neu.csye7374.Pattern.observer;
import edu.neu.csye7374.util.Logger;

public class SupplierNotifier implements InventoryObserver {
    @Override
    public void notifyLowStock(String productName, int stock) {
        Logger.warn("Stock for " + productName + " is low: " + stock + " units left.");
    }
}

