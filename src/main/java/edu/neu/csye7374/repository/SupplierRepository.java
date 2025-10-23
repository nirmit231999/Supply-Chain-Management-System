package edu.neu.csye7374.repository;

import edu.neu.csye7374.model.Supplier;

import java.util.List;

public interface SupplierRepository {
    Supplier findById(int id);
    void save(Supplier supplier);
    void update(Supplier supplier);

    List<Supplier> getAllSuppliers();
}
