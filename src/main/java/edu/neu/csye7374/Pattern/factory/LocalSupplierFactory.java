package edu.neu.csye7374.Pattern.factory;

import edu.neu.csye7374.model.Supplier;

public class LocalSupplierFactory implements SupplierFactory {
    @Override
    public Supplier createSupplier(String name, String location, String contactInfo) {
        Supplier supplier = new Supplier();
        supplier.setName(name);
        supplier.setLocation(location);
        supplier.setContactInfo(contactInfo);
        // Set additional local supplier specific attributes
        return supplier;
    }
}

