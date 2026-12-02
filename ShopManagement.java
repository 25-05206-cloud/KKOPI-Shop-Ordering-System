import java.util.ArrayList;
import java.util.Scanner;

// SHOP MANAGEMENT CONTROLLER: holds the data and performs the shop operations
public class ShopManagement {

    private static final int MAX_ID = 999999;

    private final ArrayList<MenuProduct> products = new ArrayList<MenuProduct>();
    private final ArrayList<Order> orders = new ArrayList<Order>();
    private final ArrayList<SalesTransaction> transactions = new ArrayList<SalesTransaction>();
    private final ArrayList<User> users = new ArrayList<User>();

    private int nextProductId = 1;
    private int nextOrderId = 1;
    private int nextTransactionId = 1;

    public ShopManagement() {
        loadSampleProducts();
        loadDefaultAccounts();
    }

    // Sample menu (Drink and Snack objects stored as MenuProduct: Polymorphism)
    private void loadSampleProducts() {
        products.add(new Drink(nextProductId++, "Iced Americano", 85.00, 30, "Regular"));
        products.add(new Drink(nextProductId++, "Iced Spanish Latte", 110.00, 30, "Regular"));
        products.add(new Drink(nextProductId++, "Iced Caramel Macchiato", 115.00, 25, "Regular"));
        products.add(new Drink(nextProductId++, "Hot Cafe Latte", 100.00, 20, "Regular"));
        products.add(new Drink(nextProductId++, "Chocolate Drink", 95.00, 20, "Regular"));
        products.add(new Drink(nextProductId++, "Mocha Frappe", 120.00, 20, "Large"));
        products.add(new Drink(nextProductId++, "Caramel Frappe", 125.00, 20, "Large"));
        products.add(new Drink(nextProductId++, "Java Chip Frappe", 130.00, 20, "Large"));
        products.add(new Drink(nextProductId++, "Cookies and Cream Frappe", 125.00, 20, "Large"));
        products.add(new Drink(nextProductId++, "Chocolate Shake", 100.00, 20, "Regular"));
        products.add(new Drink(nextProductId++, "Strawberry Shake", 100.00, 20, "Regular"));
        products.add(new Drink(nextProductId++, "Vanilla Shake", 95.00, 20, "Regular"));
        products.add(new Drink(nextProductId++, "Cookies and Cream Shake", 110.00, 20, "Regular"));
        products.add(new Snack(nextProductId++, "Cookies", 45.00, 40, true));
    }

    // Default accounts for testing (change them before the final defense)
    private void loadDefaultAccounts() {
        users.add(new Admin("kkopishop", "powerrangers"));
        users.add(new Employee("newmember", "powerrangers"));
    }

    // ---------------- LOGIN ----------------

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    public void staffLogin(Scanner input) {

        System.out.println("\n========== STAFF LOGIN ==========");

        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {

            String username = InputHelper.readText(input, "Username: ");
            String password = InputHelper.readPassword(input, "Password: ");

            User user = authenticate(username, password);

            if (user != null) {
                System.out.println("\nWelcome, " + user.getUsername()
                        + " (" + user.getRole() + ")!");
                user.showMenu(input, this);   // Polymorphism: Admin or Employee menu
                return;
            }

            System.out.println("Incorrect username or password. Attempt "
                    + attempt + " of " + MAX_LOGIN_ATTEMPTS + ".");
        }

        System.out.println("Too many failed attempts. Returning to the main menu.");
    }

    private User authenticate(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)
                    && user.checkPassword(password)) {
                return user;
            }
        }
        return null;
    }

    // ---------------- CUSTOMER ORDERING ----------------

    public void createOrder(Scanner input) {

        if (products.isEmpty()) {
            System.out.println("There are no products available.");
            return;
        }

        System.out.println("\n========== KKOPI CUSTOMER ORDER ==========");

        String customerName = InputHelper.readText(input, "Enter your name: ");
        Order order = new Order(nextOrderId, customerName);

        displayProducts();

        boolean ordering = true;

        while (ordering) {

            int productId = InputHelper.readInt(input,
                    "\nEnter Product ID (0 to finish order): ", 0, MAX_ID);

            if (productId == 0) {
                ordering = false;
                continue;
            }

            MenuProduct selected = findProduct(productId);

            if (selected == null) {
                System.out.println("Product ID not found. Please try again.");
                continue;
            }

            if (selected.getStock() <= 0) {
                System.out.println("Sorry, this product is out of stock.");
                continue;
            }

            int quantity = InputHelper.readInt(input, "Enter quantity: ", 1, 1000);
            int alreadyInOrder = order.getQuantityOf(productId);

            if (alreadyInOrder + quantity > selected.getStock()) {
                System.out.println("Not enough stock. Available: " + selected.getStock()
                        + " (already in your order: " + alreadyInOrder + ")");
                continue;
            }

            order.addItem(selected, quantity);

            System.out.println(quantity + " x " + selected.getName()
                    + " added to the order.");
        }

        if (order.isEmpty()) {
            System.out.println("No items were added. Order cancelled.");
            return;
        }

        displayOrderSummary(order);

        System.out.println("\n[1] Place order");
        System.out.println("[2] Cancel order");

        int confirm = InputHelper.readInt(input, "Choose: ", 1, 2);

        if (confirm == 2) {
            System.out.println("Order cancelled.");
            return;
        }

        orders.add(order);
        nextOrderId++;

        System.out.println("\nOrder #" + order.getId() + " placed. Status: "
                + order.getStatus());
        System.out.println("Please go to the counter and give your order number for payment.");
    }

    private void displayOrderSummary(Order order) {

        System.out.println("\n--------------- ORDER SUMMARY ---------------");

        for (OrderItem item : order.getItems()) {
            System.out.printf("%-25s x%-3d PHP %8.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getSubtotal());
        }

        System.out.println("----------------------------------------------");
        System.out.printf("TOTAL: PHP %.2f%n", order.computeTotal());
    }

    // ---------------- ORDER MANAGEMENT (EMPLOYEE) ----------------

    public void displayActiveOrders() {

        System.out.println("\n========== ACTIVE ORDERS ==========");

        boolean found = false;

        for (Order order : orders) {

            if (order.getStatus() == OrderStatus.COMPLETED) {
                continue;
            }

            found = true;

            System.out.printf("Order #%d | %s | Status: %s | Total: PHP %.2f%n",
                    order.getId(), order.getCustomerName(),
                    order.getStatus(), order.computeTotal());

            for (OrderItem item : order.getItems()) {
                System.out.printf("      %d x %s%n",
                        item.getQuantity(), item.getProduct().getName());
            }
        }

        if (!found) {
            System.out.println("No pending or preparing orders.");
        }
    }

    public void updateOrderStatus(Scanner input) {

        displayActiveOrders();

        if (countOrders(OrderStatus.PENDING) == 0) {
            System.out.println("There are no pending orders to update.");
            return;
        }

        int id = InputHelper.readInt(input, "\nEnter Order # to start preparing (0 to go back): ", 0, MAX_ID);

        if (id == 0) {
            return;
        }

        Order order = findOrder(id);

        if (order == null || order.getStatus() != OrderStatus.PENDING) {
            System.out.println("No pending order with that number.");
            return;
        }

        order.markPreparing();
        System.out.println("Order #" + order.getId() + " is now " + order.getStatus() + ".");
    }

    public void processPayment(Scanner input) {

        displayActiveOrders();

        if (countOrders(OrderStatus.PREPARING) == 0) {
            System.out.println("There are no orders being prepared. "
                    + "Update a pending order first.");
            return;
        }

        int id = InputHelper.readInt(input, "\nEnter Order # to complete and pay (0 to go back): ", 0, MAX_ID);

        if (id == 0) {
            return;
        }

        Order order = findOrder(id);

        if (order == null || order.getStatus() != OrderStatus.PREPARING) {
            System.out.println("No order with that number is being prepared.");
            return;
        }

        if (!hasEnoughStock(order)) {
            System.out.println("Restock the product(s) first, then try again.");
            return;
        }

        displayOrderSummary(order);

        String paymentMethod = readPaymentMethod(input);
        double total = order.computeTotal();
        double amountPaid = InputHelper.readDouble(input, "Enter amount paid: ", 0);

        if (amountPaid < total) {
            System.out.println("Insufficient payment. Transaction was not recorded.");
            return;
        }

        // Deduct inventory only after the payment is sufficient
        for (OrderItem item : order.getItems()) {
            try {
                item.getProduct().reduceStock(item.getQuantity());
            } catch (InsufficientStockException e) {
                System.out.println(e.getMessage());
            }
        }

        order.markCompleted();

        SalesTransaction transaction = new SalesTransaction(
                nextTransactionId++, order, paymentMethod, amountPaid);
        transactions.add(transaction);

        new Receipt(transaction).generateReceipt();
        System.out.println("Transaction successfully recorded.");

        for (OrderItem item : order.getItems()) {
            if (item.getProduct().isLowStock()) {
                System.out.println("LOW STOCK ALERT: " + item.getProduct().getName()
                        + " (" + item.getProduct().getStock() + " left)");
            }
        }
    }

    private boolean hasEnoughStock(Order order) {

        boolean enough = true;

        for (OrderItem item : order.getItems()) {
            MenuProduct product = item.getProduct();
            if (item.getQuantity() > product.getStock()) {
                System.out.println("Not enough stock for " + product.getName()
                        + ". Available: " + product.getStock()
                        + ", needed: " + item.getQuantity());
                enough = false;
            }
        }

        return enough;
    }

    private String readPaymentMethod(Scanner input) {

        System.out.println("\nPayment Method");
        System.out.println("[1] Cash");
        System.out.println("[2] GCash (recorded manually)");

        int choice = InputHelper.readInt(input, "Choose payment method: ", 1, 2);

        return choice == 1 ? "Cash" : "GCash";
    }

    // ---------------- PRODUCT MANAGEMENT (ADMIN) ----------------

    public void manageProducts(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("[1] View Products");
            System.out.println("[2] Add Product");
            System.out.println("[3] Update Product");
            System.out.println("[4] Delete Product");
            System.out.println("[5] Back");

            int choice = InputHelper.readInt(input, "Choose: ", 1, 5);

            switch (choice) {
                case 1:
                    displayProducts();
                    break;
                case 2:
                    addProduct(input);
                    break;
                case 3:
                    updateProduct(input);
                    break;
                case 4:
                    deleteProduct(input);
                    break;
                case 5:
                    back = true;
                    break;
            }
        }
    }

    private void addProduct(Scanner input) {

        System.out.println("\nSelect Product Type:");
        System.out.println("[1] Drink");
        System.out.println("[2] Snack");
        int typeChoice = InputHelper.readInt(input, "Choice: ", 1, 2);

        String name = InputHelper.readText(input, "Enter product name: ");
        double price = InputHelper.readDouble(input, "Enter product price (PHP): ", 0.01);
        int stock = InputHelper.readInt(input, "Enter starting stock: ", 0, 100000);

        if (typeChoice == 1) {
            System.out.print("Enter drink size (Regular / Large, blank = Regular): ");
            String size = input.nextLine();
            products.add(new Drink(nextProductId++, name, price, stock, size));
        } else {
            int baked = InputHelper.readInt(input, "Freshly baked? [1] Yes  [2] No: ", 1, 2);
            products.add(new Snack(nextProductId++, name, price, stock, baked == 1));
        }

        System.out.println("Product added successfully.");
    }

    private void updateProduct(Scanner input) {

        displayProducts();

        int id = InputHelper.readInt(input, "Enter Product ID to update (0 to go back): ", 0, MAX_ID);

        if (id == 0) {
            return;
        }

        MenuProduct product = findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        String name = InputHelper.readText(input, "Enter new product name: ");
        double price = InputHelper.readDouble(input, "Enter new price (PHP): ", 0.01);

        product.setName(name);
        product.setPrice(price);

        System.out.println("Product information updated.");
    }

    private void deleteProduct(Scanner input) {

        displayProducts();

        int id = InputHelper.readInt(input, "Enter Product ID to delete (0 to go back): ", 0, MAX_ID);

        if (id == 0) {
            return;
        }

        MenuProduct product = findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        for (Order order : orders) {
            if (order.getStatus() != OrderStatus.COMPLETED && order.containsProduct(id)) {
                System.out.println("Cannot delete: the product is in an active order (Order #"
                        + order.getId() + ").");
                return;
            }
        }

        products.remove(product);
        System.out.println("Product deleted successfully.");
    }

    public void displayProducts() {

        System.out.println("\n---------------- KKOPI MENU ----------------");

        System.out.printf("%-5s %-26s %-8s %-14s %-10s %-8s%n",
                "ID", "PRODUCT", "TYPE", "DETAILS", "PRICE", "STOCK");

        System.out.println("---------------------------------------------------------------------------");

        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        for (MenuProduct product : products) {

            System.out.printf("%-5d %-26s %-8s %-14s PHP %-6.2f %-4d%s%n",
                    product.getId(),
                    product.getName(),
                    product.getCategoryType(),   // Polymorphic call
                    product.getDetails(),        // Polymorphic call
                    product.getPrice(),
                    product.getStock(),
                    product.isLowStock() ? " LOW" : "");
        }
    }

    // ---------------- INVENTORY MANAGEMENT (ADMIN) ----------------

    public void manageInventory(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("[1] View Stock Levels");
            System.out.println("[2] View Low-Stock Items");
            System.out.println("[3] Restock a Product");
            System.out.println("[4] Back");

            int choice = InputHelper.readInt(input, "Choose: ", 1, 4);

            switch (choice) {
                case 1:
                    displayProducts();
                    break;
                case 2:
                    displayLowStock();
                    break;
                case 3:
                    restockProduct(input);
                    break;
                case 4:
                    back = true;
                    break;
            }
        }
    }

    private void displayLowStock() {

        System.out.println("\n---- LOW-STOCK ITEMS (" + MenuProduct.LOW_STOCK_LEVEL
                + " or fewer) ----");

        boolean found = false;

        for (MenuProduct product : products) {
            if (product.isLowStock()) {
                found = true;
                System.out.printf("%-5d %-26s Stock: %d%n",
                        product.getId(), product.getName(), product.getStock());
            }
        }

        if (!found) {
            System.out.println("All products have enough stock.");
        }
    }

    private void restockProduct(Scanner input) {

        displayProducts();

        int id = InputHelper.readInt(input, "\nEnter Product ID to restock (0 to go back): ", 0, MAX_ID);

        if (id == 0) {
            return;
        }

        MenuProduct product = findProduct(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int quantity = InputHelper.readInt(input, "Enter quantity to add: ", 1, 100000);

        product.addStock(quantity);

        System.out.println("Inventory updated. New stock for "
                + product.getName() + ": " + product.getStock());
    }

    // ---------------- SALES AND TRANSACTIONS ----------------

    public void displaySalesReport() {

        System.out.println("\n========== KKOPI SALES REPORT ==========");

        double totalSales = 0;
        double cashSales = 0;
        double gcashSales = 0;

        for (SalesTransaction transaction : transactions) {
            totalSales += transaction.getTotalAmount();
            if (transaction.getPaymentMethod().equals("Cash")) {
                cashSales += transaction.getTotalAmount();
            } else {
                gcashSales += transaction.getTotalAmount();
            }
        }

        System.out.println("Number of completed transactions: " + transactions.size());
        System.out.printf("Cash sales:  PHP %.2f%n", cashSales);
        System.out.printf("GCash sales: PHP %.2f%n", gcashSales);
        System.out.printf("Total recorded sales: PHP %.2f%n", totalSales);

        if (transactions.isEmpty()) {
            System.out.println("No sales have been recorded yet.");
        }
    }

    public void displayTransactions() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (SalesTransaction transaction : transactions) {
            System.out.printf("Transaction %d | Order #%d | %s | %s | Total: PHP %.2f%n",
                    transaction.getId(),
                    transaction.getOrder().getId(),
                    transaction.getDateTimeText(),
                    transaction.getPaymentMethod(),
                    transaction.getTotalAmount());
        }
    }

    // ---------------- USER ACCOUNT MANAGEMENT (ADMIN) ----------------

    public void manageAccounts(Scanner input) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== ACCOUNT MANAGEMENT ==========");
            System.out.println("[1] View Accounts");
            System.out.println("[2] Add Employee Account");
            System.out.println("[3] Remove Employee Account");
            System.out.println("[4] Back");

            int choice = InputHelper.readInt(input, "Choose: ", 1, 4);

            switch (choice) {
                case 1:
                    displayAccounts();
                    break;
                case 2:
                    addEmployee(input);
                    break;
                case 3:
                    removeEmployee(input);
                    break;
                case 4:
                    back = true;
                    break;
            }
        }
    }

    private void displayAccounts() {

        System.out.println("\n---- ACCOUNTS ----");

        for (User user : users) {
            System.out.printf("%-15s %s%n", user.getUsername(), user.getRole());
        }
    }

    private void addEmployee(Scanner input) {

        String username = InputHelper.readText(input, "Enter new employee username: ");

        if (findUser(username) != null) {
            System.out.println("That username already exists.");
            return;
        }

        String password;

        while (true) {
            password = InputHelper.readPassword(input, "Enter password (at least 4 characters): ");
            if (password.length() >= 4) {
                break;
            }
            System.out.println("Password is too short.");
        }

        users.add(new Employee(username, password));
        System.out.println("Employee account created.");
    }

    private void removeEmployee(Scanner input) {

        displayAccounts();

        String username = InputHelper.readText(input, "Enter employee username to remove: ");
        User user = findUser(username);

        if (user == null) {
            System.out.println("Account not found.");
            return;
        }

        if (!(user instanceof Employee)) {
            System.out.println("Only employee accounts can be removed.");
            return;
        }

        users.remove(user);
        System.out.println("Employee account removed.");
    }

    // ---------------- SEARCH HELPERS ----------------

    private MenuProduct findProduct(int id) {
        for (MenuProduct product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private Order findOrder(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    private User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    private int countOrders(OrderStatus status) {
        int count = 0;
        for (Order order : orders) {
            if (order.getStatus() == status) {
                count++;
            }
        }
        return count;
    }
}
