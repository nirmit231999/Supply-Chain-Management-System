package edu.neu.csye7374.controller;

import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.service.InventoryService;
import java.util.List;
public class InventoryController {
    private InventoryService service = new InventoryService();

    public void addInventory(Inventory inventory) {
        service.addInventory(inventory);
    }

    public void viewInventoryHierarchy() {
        service.displayInventoryStructure();
    }

    public void updateStock(int productId, int quantity) {
        service.updateStockLevel(productId, quantity);
    }


}
