package edu.neu.csye7374.repository;

import edu.neu.csye7374.model.Inventory;

import java.util.List;

public interface InventoryRepository {
    Inventory findById(int id);

    void update(Inventory inventory);
    void save(Inventory inventory);

    List<Inventory> getAllInventory();
}

