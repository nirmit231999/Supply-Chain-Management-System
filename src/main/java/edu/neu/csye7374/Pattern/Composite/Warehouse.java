package edu.neu.csye7374.Pattern.Composite;

import java.util.*;
import edu.neu.csye7374.util.Logger;

public class Warehouse extends InventoryComponent {
    private String name;
    private List<InventoryComponent> shelves = new ArrayList<>();

    public Warehouse(String name) {
        this.name = name;
    }

    @Override
    public void add(InventoryComponent component) {
        shelves.add(component);
    }

    @Override
    public List<InventoryComponent> getChildren() {
        return shelves;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void display() {
        Logger.info("Warehouse: " + name);
        for (InventoryComponent shelf : shelves) {
            shelf.display();
        }
    }
}