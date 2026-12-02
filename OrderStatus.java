// Possible stages of a customer order (Order Management feature)
public enum OrderStatus {
    PENDING("Pending"),
    PREPARING("Preparing"),
    COMPLETED("Completed");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
