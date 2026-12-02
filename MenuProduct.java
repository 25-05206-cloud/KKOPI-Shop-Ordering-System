// ABSTRACT PARENT CLASS (Abstraction + Inheritance base)
public abstract class MenuProduct {

    public static final int LOW_STOCK_LEVEL = 10;

    // Encapsulation: all attributes are private
    private final int id;
    private String name;
    private double price;
    private int stock;

    public MenuProduct(int id, String name, double price, int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.id = id;
        setName(name);
        setPrice(price);
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Setters validate values so the data stays correct
    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public final void setPrice(double price) {
        if (!(price > 0)) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        this.price = price;
    }

    public void addStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to add must be positive.");
        }
        stock += quantity;
    }

    public void reduceStock(int quantity) throws InsufficientStockException {
        if (quantity > stock) {
            throw new InsufficientStockException(name, stock, quantity);
        }
        stock -= quantity;
    }

    public boolean isLowStock() {
        return stock <= LOW_STOCK_LEVEL;
    }

    // Abstract methods: each subclass gives its own version (Polymorphism)
    public abstract String getCategoryType();

    public abstract String getDetails();
}
