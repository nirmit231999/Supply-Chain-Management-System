package edu.neu.csye7374.controller;

import edu.neu.csye7374.SupplyChainManager;
import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.Pattern.proxy.SupplierProxy;
import edu.neu.csye7374.service.SupplierService;
import edu.neu.csye7374.util.Logger;

import java.util.List;

public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController() {
        // Initialize with the repository from SupplyChainManager
        this.supplierService = new SupplierService(SupplyChainManager.supplierRepository);
        List<Supplier> suppliers = supplierService.getAllSuppliers(); // assumes this exists
        supplierService.printSupplierList(suppliers);
    }

    // For dependency injection in tests
    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    // Abstract Factory Pattern implementation for supplier types
    public void createLocalSupplier(String name, String location, String contactInfo) {
        Supplier supplier = supplierService.createSupplier(name, location, contactInfo, true);
        Logger.success("Local supplier created: " + name);
    }

    public void createInternationalSupplier(String name, String location, String contactInfo) {
        Supplier supplier = supplierService.createSupplier(name, location, contactInfo, false);
        Logger.success("International supplier created: " + name);
    }

    // Proxy Pattern implementation for lazy loading
    public void displaySupplierDetails(int supplierId) {
        // Using the existing SupplierProxy for lazy loading
        SupplierProxy proxy = new SupplierProxy(supplierId);
        Logger.info("Supplier Name: " + proxy.getName());
        Logger.info("Supplier Location: " + proxy.getLocation());
        Logger.info("Supplier Contact: " + proxy.getContactInfo());
    }

    public void updateSupplier(int id, String name, String location, String contactInfo) {
        boolean updated = supplierService.updateSupplier(id, name, location, contactInfo);
        if (updated) {
            Logger.success("Supplier updated: " + id);
        } else {
            Logger.error("Supplier not found: " + id);
        }
    }
}
