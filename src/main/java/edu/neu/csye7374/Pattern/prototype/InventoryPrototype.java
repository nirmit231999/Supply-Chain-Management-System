package edu.neu.csye7374.Pattern.prototype;

import edu.neu.csye7374.model.Inventory;

public class InventoryPrototype {
    private Inventory inventory;

    public InventoryPrototype(Inventory inventory) {
        this.inventory = inventory;
    }

    public Inventory cloneInventory() {
        Inventory cloned = new Inventory();
        cloned.setName(inventory.getName());
        cloned.setStock(inventory.getStock());
        cloned.setDescription(inventory.getDescription());
        cloned.setSupplier(inventory.getSupplier());
        return cloned;
    }
}