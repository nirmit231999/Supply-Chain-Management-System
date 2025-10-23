package edu.neu.csye7374.Pattern.observer;

public interface InventoryObserver {
    void notifyLowStock(String productName, int stock);
}