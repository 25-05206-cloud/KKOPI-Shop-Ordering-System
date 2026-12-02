import java.util.Scanner;

// Employee (Cashier/Barista): processes orders and payments
public class Employee extends User {

    public Employee(String username, String password) {
        super(username, password, "Employee");
    }

    @Override
    public void showMenu(Scanner input, ShopManagement shop) {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n========== EMPLOYEE MENU (" + getUsername() + ") ==========");
            System.out.println("[1] View Orders");
            System.out.println("[2] Update Order Status (Pending -> Preparing)");
            System.out.println("[3] Process Payment (Preparing -> Completed)");
            System.out.println("[4] Logout");

            int choice = InputHelper.readInt(input, "Enter your choice: ", 1, 4);

            switch (choice) {
                case 1:
                    viewOrders(shop);
                    break;
                case 2:
                    updateOrderStatus(input, shop);
                    break;
                case 3:
                    processPayment(input, shop);
                    break;
                case 4:
                    System.out.println("Logged out.");
                    loggedIn = false;
                    break;
            }
        }
    }

    public void viewOrders(ShopManagement shop) {
        shop.displayActiveOrders();
    }

    public void updateOrderStatus(Scanner input, ShopManagement shop) {
        shop.updateOrderStatus(input);
    }

    public void processPayment(Scanner input, ShopManagement shop) {
        shop.processPayment(input);
    }
}
