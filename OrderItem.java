// One product and its quantity inside an order
public class OrderItem {

    private final MenuProduct product;
    private int quantity;

    public OrderItem(MenuProduct product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public MenuProduct getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {
        quantity += amount;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
