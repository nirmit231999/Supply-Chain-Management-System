package edu.neu.csye7374.Pattern.observer;

import java.util.*;

public class InventorySubject {
    private List<InventoryObserver> observers = new ArrayList<>();

    public void addObserver(InventoryObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(InventoryObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String productName, int stock) {
        for (InventoryObserver observer : observers) {
            observer.notifyLowStock(productName, stock);
        }
    }
}