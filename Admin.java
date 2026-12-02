import java.util.Scanner;

// Administrator / Shop Owner: manages products, inventory, sales, accounts
public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password, "Admin");
    }

    @Override
    public void showMenu(Scanner input, ShopManagement shop) {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n========== ADMIN MENU (" + getUsername() + ") ==========");
            System.out.println("[1] Manage Products");
            System.out.println("[2] Inventory Management");
            System.out.println("[3] Sales Report");
            System.out.println("[4] View Transactions");
            System.out.println("[5] Manage Accounts");
            System.out.println("[6] Logout");

            int choice = InputHelper.readInt(input, "Enter your choice: ", 1, 6);

            switch (choice) {
                case 1:
                    manageMenu(input, shop);
                    break;
                case 2:
                    manageInventory(input, shop);
                    break;
                case 3:
                    viewSales(shop);
                    break;
                case 4:
                    shop.displayTransactions();
                    break;
                case 5:
                    manageAccounts(input, shop);
                    break;
                case 6:
                    System.out.println("Logged out.");
                    loggedIn = false;
                    break;
            }
        }
    }

    public void manageMenu(Scanner input, ShopManagement shop) {
        shop.manageProducts(input);
    }

    public void manageInventory(Scanner input, ShopManagement shop) {
        shop.manageInventory(input);
    }

    public void viewSales(ShopManagement shop) {
        shop.displaySalesReport();
    }

    public void manageAccounts(Scanner input, ShopManagement shop) {
        shop.manageAccounts(input);
    }
}
