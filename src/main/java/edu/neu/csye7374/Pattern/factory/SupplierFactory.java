package edu.neu.csye7374.Pattern.factory;

import edu.neu.csye7374.model.Supplier;

public interface SupplierFactory {
    Supplier createSupplier(String name, String location, String contactInfo);
}
