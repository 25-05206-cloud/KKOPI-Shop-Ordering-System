import java.util.Scanner;

// MAIN CLASS: entry point and main menu
class Kkopimain {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ShopManagement shop = new ShopManagement();

        System.out.println("================================================");
        System.out.println("       KKOPI SHOP ORDERING AND MANAGEMENT");
        System.out.println("================================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("[1] Customer Order");
            System.out.println("[2] Staff Login");
            System.out.println("[3] Exit");

            int choice = ShopManagement.readInt(input, "Enter your choice: ", 1, 3);

            switch (choice) {

                case 1:
                    shop.createOrder(input);
                    break;

                case 2:
                    shop.staffLogin(input);
                    break;

                case 3:
                    System.out.println("\nThank you for visiting KKOPI!");
                    running = false;
                    break;
            }
        }

        input.close();
    }
}
