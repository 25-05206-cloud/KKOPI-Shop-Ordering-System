// SUBCLASS: DRINK
public class Drink extends MenuProduct {

    private String size;

    public Drink(int id, String name, double price, int stock, String size) {
        super(id, name, price, stock);
        setSize(size);
    }

    public String getSize() {
        return size;
    }

    public final void setSize(String size) {
        this.size = (size == null || size.trim().isEmpty()) ? "Regular" : size.trim();
    }

    @Override
    public String getCategoryType() {
        return "Drink";
    }

    @Override
    public String getDetails() {
        return "Size: " + size;
    }
}
