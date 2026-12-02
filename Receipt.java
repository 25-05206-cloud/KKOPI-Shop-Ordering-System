// Generates the itemized receipt of a transaction
public class Receipt {

    private final SalesTransaction transaction;

    public Receipt(SalesTransaction transaction) {
        this.transaction = transaction;
    }

    public void generateReceipt() {
        Order order = transaction.getOrder();

        System.out.println("\n========== OFFICIAL RECEIPT ==========");
        System.out.println("KKOPI SHOP");
        System.out.println("Transaction ID: " + transaction.getId()
                + " | Order #" + order.getId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Date: " + transaction.getDateTimeText());
        System.out.println("----------------------------------------------");

        for (OrderItem item : order.getItems()) {
            System.out.printf("%-25s x%-3d PHP %8.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getSubtotal());
        }

        System.out.println("----------------------------------------------");
        System.out.printf("TOTAL: PHP %.2f%n", transaction.getTotalAmount());
        System.out.println("Payment method: " + transaction.getPaymentMethod());
        System.out.printf("Amount paid: PHP %.2f%n", transaction.getAmountPaid());
        System.out.printf("Change: PHP %.2f%n", transaction.computeChange());
        System.out.println("Thank you for visiting KKOPI!");
    }
}
