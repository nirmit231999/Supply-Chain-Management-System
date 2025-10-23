package edu.neu.csye7374;

import edu.neu.csye7374.controller.InventoryController;
import edu.neu.csye7374.controller.OrderController;
import edu.neu.csye7374.controller.SupplierController;
import edu.neu.csye7374.enums.PaymentMethod;
import edu.neu.csye7374.enums.ShippingMethod;
import edu.neu.csye7374.model.Inventory;
import edu.neu.csye7374.model.Order;
import edu.neu.csye7374.model.Supplier;
import edu.neu.csye7374.repository.*;
import edu.neu.csye7374.service.InventoryService;
import edu.neu.csye7374.service.OrderService;
import edu.neu.csye7374.service.PaymentService;
import edu.neu.csye7374.util.Logger;

import java.util.List;

public class SupplyChainManager {

    public static OrderRepository orderRepository;
    public static InventoryRepository inventoryRepository;
    public static PaymentRepository paymentRepository;
    public static SupplierRepository supplierRepository;
    public static OrderItemRepository orderItemRepository;
    public static InventoryService inventoryService;
    public static PaymentService paymentService;
    public static OrderService orderService;

    // Make controllers static and initialize them here
    public static OrderController orderController;
    public static InventoryController inventoryController;
    public static SupplierController supplierController;

    // Static fields to store IDs of sample inventory items
    public static int laptopId = -1;
    public static int keyboardId = -1;
    public static int monitorId = -1;


    static {
        orderRepository = new OrderRepositoryImpl();
        inventoryRepository = new InventoryRepositoryImpl();
        paymentRepository = new PaymentRepositoryImpl();
        supplierRepository = new SupplierRepositoryImpl();
        orderItemRepository = new OrderItemRepositoryImpl();

        inventoryService = new InventoryService();
        paymentService = new PaymentService();
        orderService = new OrderService(orderRepository, inventoryService, paymentService);

        // Initialize controllers here
        orderController = new OrderController(); // Assuming OrderController's constructor handles its dependencies
        inventoryController = new InventoryController();
        supplierController = new SupplierController();
    }

    public static void demo() {
        orderManagementDemo();
        inventoryManagementDemo();
        supplierManagementDemo();
        printOrderSummary();
    }

    // New method to initialize sample data
    public static void initializeSampleData() {
        Logger.info("Initializing sample data...");

        // Create some suppliers
        supplierController.createLocalSupplier("TechCorp", "Boston", "contact@techcorp.com");
        supplierController.createInternationalSupplier("GlobalSupplies", "Berlin", "info@globalsupplies.net");

        // Create some inventory items
        // Need to get the created suppliers first to link them
        List<Supplier> suppliers = supplierRepository.getAllSuppliers();
        Supplier techCorp = null;
        Supplier globalSupplies = null;
        if (suppliers != null && suppliers.size() >= 2) {
            techCorp = suppliers.get(0); // Assuming TechCorp is the first one created
            globalSupplies = suppliers.get(1); // Assuming GlobalSupplies is the second one created
        }

        Inventory laptop = new Inventory();
        laptop.setName("Laptop Pro");
        laptop.setDescription("High-performance laptop");
        laptop.setStock(50);
        laptop.setSupplier(techCorp);
        inventoryService.addInventory(laptop);
        laptopId = laptop.getId(); // Store the ID

        Inventory keyboard = new Inventory();
        keyboard.setName("Mechanical Keyboard");
        keyboard.setDescription("Gaming keyboard with RGB");
        keyboard.setStock(100);
        keyboard.setSupplier(techCorp);
        inventoryService.addInventory(keyboard);
        keyboardId = keyboard.getId(); // Store the ID

        Inventory monitor = new Inventory();
        monitor.setName("4K Monitor");
        monitor.setDescription("Ultra HD display");
        monitor.setStock(30);
        monitor.setSupplier(globalSupplies);
        inventoryService.addInventory(monitor);
        monitorId = monitor.getId(); // Store the ID

        Logger.info("Sample data initialized.");
    }


    private static void printOrderSummary() {
        List<Order> li = orderService.getAllOrders();
        orderService.printOrderSummaryList(li);
    }

    private static void orderManagementDemo() {
        // Use the static orderController
        // OrderController orderController = new OrderController(); // Remove this local initialization
        // Use the dynamically obtained IDs
        Inventory i1 = inventoryService.getItem(laptopId);
        Inventory i2 = inventoryService.getItem(keyboardId);
        orderController.createOrder("Alice Johnson", i1, i2, 1, 2, PaymentMethod.Stripe, ShippingMethod.FlatRate);
        // Assuming monitorId is used for i3, and another product for i4
        Inventory i3 = inventoryService.getItem(monitorId);
        // For i4, we need another product or create one. For now, let's use keyboardId again for demo.
        Inventory i4 = inventoryService.getItem(keyboardId);
        orderController.createOrder("Mark Spencer", i3, i4, 4, 7, PaymentMethod.PayPal, ShippingMethod.WeightBased);
        orderController.updateOrder();

        orderController.trackOrder(2);
        orderController.trackOrder(2);
        orderController.cancelOrder(2);
    }
    private static void inventoryManagementDemo() {
        // Use the static inventoryController
        // InventoryController inventoryController = new InventoryController(); // Remove this local initialization
        Logger.info("--- Inventory Management Demo ---");

        inventoryController.viewInventoryHierarchy();
        List<Inventory> li = inventoryService.getAllInventory();
        inventoryService.printInventoryList(li);
        inventoryController.updateStock(laptopId, 10); // Use laptopId
       // inventoryController.updateStock(999, 5);

        Inventory original = SupplyChainManager.inventoryService.getItem(keyboardId); // Use keyboardId
        if (original != null) {
            Inventory cloned = SupplyChainManager.inventoryService.cloneInventory(original);
            cloned.setName("Mechanical Keyboard - Variant"); // Changed name to avoid conflict
            cloned.setStock(80);
            SupplyChainManager.inventoryService.addInventory(cloned);
            Logger.success("Cloned inventory item added: " + cloned.getName());
        }
    }

    private static void supplierManagementDemo() {
        Logger.info("--- Supplier Management Demo ---");

        // Use the static supplierController
        // SupplierController supplierController = new SupplierController(); // Remove this local initialization

        supplierController.createLocalSupplier("ABC Local Supplies", "New York", "contact@abclocal.com");
        supplierController.createInternationalSupplier("Global Parts Inc.", "Shanghai", "info@globalparts.com");


        Logger.info("--- Demonstrating Lazy Loading with Proxy Pattern ---\n");
        supplierController.displaySupplierDetails(1);

        // Use the static inventoryController
        // InventoryController inventoryController = new InventoryController(); // Remove this local initialization
        inventoryController.updateStock(laptopId, 10); // Use laptopId
    }


}
