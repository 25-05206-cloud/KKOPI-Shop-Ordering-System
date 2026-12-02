// Custom exception used by Exception Handling (thrown when stock is not enough)
public class InsufficientStockException extends Exception {

    private static final long serialVersionUID = 1L;

    public InsufficientStockException(String productName, int available, int requested) {
        super("Not enough stock for " + productName
                + ". Available: " + available + ", requested: " + requested + ".");
    }
}
