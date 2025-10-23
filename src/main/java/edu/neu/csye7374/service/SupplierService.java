package edu.neu.csye7374.service;

import edu.neu.csye7374.SupplyChainManager;
import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.repository.SupplierRepository;
import edu.neu.csye7374.util.Logger;

import java.util.List;

public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Supplier createSupplier(String name, String location, String contactInfo, boolean isLocal) {
        Supplier supplier = new Supplier();
        supplier.setName(name);
        supplier.setLocation((isLocal ? "Local: " : "International: ") + location);
        supplier.setContactInfo(contactInfo);
        supplierRepository.save(supplier);
        return supplier;
    }

    public Supplier findSupplierById(int id) {
        return supplierRepository.findById(id);
    }

    public boolean updateSupplier(int id, String name, String location, String contactInfo) {
        Supplier supplier = supplierRepository.findById(id);
        if (supplier != null) {
            supplier.setName(name);
            supplier.setLocation(location);
            supplier.setContactInfo(contactInfo);
            supplierRepository.update(supplier);
            return true;
        }
        return false;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.getAllSuppliers();
    }

    public void printSupplierList(List<Supplier> supplierList) {
        Logger.info("\n========== SUPPLIER LIST ==========");
        Logger.info(String.format("%-10s %-25s %-15s %-30s", "Supplier ID", "Name", "Location", "Contact Info"));
        Logger.info("-------------------------------------------------------------------------------");

        for (Supplier s : supplierList) {
            Logger.info(String.format("%-10d %-25s %-15s %-30s",
                    s.getId(), s.getName(), s.getLocation(), s.getContactInfo()));
        }

        Logger.info("===============================================\n");
    }
}
