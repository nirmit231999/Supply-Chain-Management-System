package edu.neu.csye7374.Pattern.proxy;

import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.repository.SupplierRepository;
import edu.neu.csye7374.repository.SupplierRepositoryImpl;

public class SupplierProxy extends Supplier {
    private Supplier realSupplier;
    private final int supplierId;
    private final SupplierRepository supplierRepository;

    public SupplierProxy(int supplierId) {
        this.supplierId = supplierId;
        this.supplierRepository = new SupplierRepositoryImpl();
    }

    private Supplier getRealSupplier() {
        if (realSupplier == null) {
            realSupplier = supplierRepository.findById(supplierId);
        }
        return realSupplier;
    }

    @Override
    public String getName() {
        return getRealSupplier().getName();
    }

    @Override
    public String getLocation() {
        return getRealSupplier().getLocation();
    }

    @Override
    public String getContactInfo() {
        return getRealSupplier().getContactInfo();
    }
}
