package edu.neu.csye7374.Pattern.Composite;

import java.util.*;

public abstract class InventoryComponent {
    public void add(InventoryComponent component) { throw new UnsupportedOperationException(); }
    public void remove(InventoryComponent component) { throw new UnsupportedOperationException(); }
    public List<InventoryComponent> getChildren() { return new ArrayList<>(); }
    public String getName() { return ""; }
    public int getStock() { return 0; }
    public void display() { }
}