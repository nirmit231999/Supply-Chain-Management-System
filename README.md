# Supply Chain Management System

## Project Overview

This project implements a basic Supply Chain Management (SCM) system designed to demonstrate various software design patterns in a practical context. The system provides functionalities for managing orders, inventory, and suppliers, offering a clear and interactive user interface built with Swing.

## Purpose

The primary purpose of this project is to showcase the application of different object-oriented design patterns to solve common software engineering problems within an SCM domain. It serves as a learning tool to understand how these patterns can improve code structure, maintainability, and extensibility.

## Features

The system currently supports the following core functionalities:

*   **Order Management:**
    *   Create new customer orders with multiple products, quantities, payment methods, and shipping methods.
    *   View a list of all existing orders with their details (ID, Customer, Status, Total Cost, Shipping Method, Created At).
    *   Advance the status of an order (e.g., from Pending to Shipped, Shipped to Delivered) through a defined workflow.
*   **Inventory Management:**
    *   Create new products (inventory items) with details like name, description, initial stock, and an optional associated supplier.
    *   Update the stock quantity for existing products.
    *   View a comprehensive list of all inventory items, including their associated supplier.
*   **Supplier Management:**
    *   Create new local or international suppliers with contact information.
    *   View details for a specific supplier by ID.
    *   View a list of all registered suppliers.
*   **Sample Data Initialization:** The system automatically populates some sample suppliers and inventory items upon startup to facilitate immediate testing and interaction.

## Design Patterns Used

This project extensively utilizes various design patterns to structure its components and manage complexity:

*   **State Pattern:** Manages the lifecycle and transitions of order statuses (Pending, Shipped, Delivered, Cancelled).
*   **Adapter Pattern:** Integrates different payment gateways (Stripe, PayPal) through a common interface.
*   **Builder Pattern:** Provides a flexible way to construct `Order` objects with various optional components.
*   **Chain of Responsibility Pattern:** Handles order validation (e.g., stock validation, payment validation) by passing requests along a chain of handlers.
*   **Command Pattern:** Encapsulates actions as objects, such as updating order items.
*   **Composite Pattern:** (Implied in Inventory hierarchy, e.g., Warehouse, Shelf, ProductLeaf) Allows treating individual objects and compositions of objects uniformly.
*   **Factory Pattern:** (e.g., `SupplierFactory`, `OrderStateFactory`) Provides an interface for creating families of related or dependent objects without specifying their concrete classes.
*   **Observer Pattern:** (e.g., `CustomerNotifier`, `InventoryObserver`) Defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.
*   **Prototype Pattern:** (e.g., `InventoryPrototype`) Creates new objects by copying an existing object, used for cloning inventory items.
*   **Proxy Pattern:** (e.g., `SupplierProxy`) Provides a surrogate or placeholder for another object to control access to it, used for lazy loading supplier details.
*   **Strategy Pattern:** (e.g., `ShippingCostStrategy`) Defines a family of algorithms, encapsulates each one, and makes them interchangeable, used for calculating shipping costs.

## Getting Started

Follow these instructions to set up and run the project on your local machine.

### Prerequisites

*   **Java Development Kit (JDK) 17 or higher:** Ensure you have a compatible JDK installed.
*   **Apache Maven 3.x:** Maven is used for project build automation and dependency management.

### Code Setup

1.  **Clone the Repository:**
    If you are using Git, clone the project repository to your local machine:
    ```bash
    git clone https://github.com/your-username/final-project-milestone-1-group-9-1.git
    ```
    Navigate into the cloned directory:
    ```bash
    cd final-project-milestone-1-group-9-1
    ```

2.  **Build the Project:**
    Use Maven to compile the project and resolve all dependencies. This command will also run any tests and package the application.
    ```bash
    mvn clean install
    ```
    This command cleans the target directory, compiles the source code, runs tests, and installs the project's JAR file into your local Maven repository.

3.  **Run the Application:**
    After a successful build, you can run the application directly from Maven. This will launch the Swing-based graphical user interface.
    ```bash
    mvn exec:java -Dexec.mainClass="edu.neu.csye7374.Driver"
    ```
    The application window should appear shortly after executing this command.

## How to Use the UI

The application features a tabbed interface for different management modules:

*   **Create Order Tab:**
    *   Enter customer details, product IDs (refer to "Available Product IDs" hint), quantities, payment method, and shipping method.
    *   Click "Create Order" to process.
*   **View Orders Tab:**
    *   Displays a table of all current orders.
    *   Click "Refresh Orders" to update the list.
    *   To advance an order's status: Enter the "Order ID to Advance" and click "Advance Status". Repeat to move from Pending -> Shipped -> Delivered.
*   **Inventory Tab:**
    *   **Create New Product:** Enter product name, description, initial stock, and an optional supplier ID. Click "Create Product".
    *   **Update Stock:** Enter a Product ID and a new stock value. Click "Update Stock".
    *   **View All Inventory:** Click "View All Inventory" to see a list of all products.
*   **Suppliers Tab:**
    *   **Create Supplier:** Enter supplier name, location, contact info, and select type (Local/International). Click "Create Supplier".
    *   **View Details:** Enter a Supplier ID and click "View Details" to see specific supplier information.
    *   **View All Suppliers:** Click "View All Suppliers" to list all registered suppliers.

## Order Status Flow (Pending to Delivered)

The order status transitions are managed by the **State Design Pattern** within the `OrderService`.

1.  **Initial State (Pending):** An order starts in the `Pending` state upon creation.
2.  **Advancing the State:** Use the "Advance Status" button in the "View Orders" tab.
    *   Calling "Advance Status" on a `Pending` order will transition it to `Shipped`.
    *   Calling "Advance Status" on a `Shipped` order will transition it to `Delivered`.
3.  **"Done" State:** The `Delivered` state signifies the completion of the order. Further attempts to advance a `Delivered` order will typically have no effect.

## Future Enhancements (Optional)

*   Implement delete and update functionalities for orders, inventory, and suppliers.
*   Add search and filtering options for lists.
*   Improve UI/UX with better validation feedback and visual design.
*   Integrate a persistent database (e.g., MySQL, PostgreSQL) instead of the in-memory H2 database for production-like scenarios.
*   Expand the application to include more complex SCM features (e.g., demand forecasting, warehouse management).