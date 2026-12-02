// SUBCLASS: SNACK
public class Snack extends MenuProduct {

    private boolean freshlyBaked;

    public Snack(int id, String name, double price, int stock, boolean freshlyBaked) {
        super(id, name, price, stock);
        this.freshlyBaked = freshlyBaked;
    }

    public boolean isFreshlyBaked() {
        return freshlyBaked;
    }

    @Override
    public String getCategoryType() {
        return "Snack";
    }

    @Override
    public String getDetails() {
        return freshlyBaked ? "Freshly baked" : "Pre-packed";
    }
}
