import java.util.ArrayList;

// A customer order with a status (Pending -> Preparing -> Completed)
public class Order {

    private final int id;
    private final String customerName;
    private final ArrayList<OrderItem> items = new ArrayList<OrderItem>();
    private OrderStatus status = OrderStatus.PENDING;

    public Order(int id, String customerName) {
        this.id = id;
        this.customerName = customerName;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public ArrayList<OrderItem> getItems() {
        return new ArrayList<OrderItem>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getQuantityOf(int productId) {
        for (OrderItem item : items) {
            if (item.getProduct().getId() == productId) {
                return item.getQuantity();
            }
        }
        return 0;
    }

    public boolean containsProduct(int productId) {
        return getQuantityOf(productId) > 0;
    }

    public void addItem(MenuProduct product, int quantity) {
        for (OrderItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                item.addQuantity(quantity);
                return;
            }
        }
        items.add(new OrderItem(product, quantity));
    }

    public double computeTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void markPreparing() {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Only pending orders can be prepared.");
        }
        status = OrderStatus.PREPARING;
    }

    public void markCompleted() {
        if (status != OrderStatus.PREPARING) {
            throw new IllegalStateException("Only orders being prepared can be completed.");
        }
        status = OrderStatus.COMPLETED;
    }
}
