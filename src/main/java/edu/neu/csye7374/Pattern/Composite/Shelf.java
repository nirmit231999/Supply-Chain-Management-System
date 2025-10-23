package edu.neu.csye7374.Pattern.Composite;

import java.util.*;
import edu.neu.csye7374.util.Logger;

public class Shelf extends InventoryComponent {
    private String name;
    private List<InventoryComponent> products = new ArrayList<>();

    public Shelf(String name) {
        this.name = name;
    }

    @Override
    public void add(InventoryComponent component) {
        products.add(component);
    }

    @Override
    public List<InventoryComponent> getChildren() {
        return products;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void display() {
        Logger.info("  Shelf: " + name);
        for (InventoryComponent product : products) {
            product.display();
        }
    }
}