package edu.neu.csye7374.Pattern.Composite;

import edu.neu.csye7374.util.Logger;

public class ProductLeaf extends InventoryComponent {
    private String name;
    private int stock;

    public ProductLeaf(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getStock() {
        return stock;
    }

    @Override
    public void display() {
        Logger.info("    Product: " + name + " | Stock: " + stock);
    }
}