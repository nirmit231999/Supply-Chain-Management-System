package edu.neu.csye7374.Pattern.observer;
import edu.neu.csye7374.util.Logger;

public class WarehouseManagerNotifier implements InventoryObserver {
    @Override
    public void notifyLowStock(String productName, int stock) {
        Logger.warn("Warehouse Manager Alert: Only " + stock + " units left for " + productName);
    }
}
