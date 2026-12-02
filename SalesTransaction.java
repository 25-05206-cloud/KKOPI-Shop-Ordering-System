import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Record of a completed sale
public class SalesTransaction {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final int id;
    private final Order order;
    private final double totalAmount;
    private final String paymentMethod;
    private final double amountPaid;
    private final LocalDateTime dateTime;

    public SalesTransaction(int id, Order order, String paymentMethod, double amountPaid) {
        this.id = id;
        this.order = order;
        this.totalAmount = order.computeTotal();
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        this.dateTime = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getDateTimeText() {
        return dateTime.format(FORMAT);
    }

    public double computeChange() {
        return amountPaid - totalAmount;
    }
}
