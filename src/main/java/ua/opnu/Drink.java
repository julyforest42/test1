package ua.opnu;

public class Drink extends Product implements Discountable {
    private boolean isCold;

    Drink(String name, double price, boolean isCold) {
        super(name, price);
        this.isCold = isCold;
    }

    @Override
    public String getInfo() {
        return get_name() + (isCold ? " [cold]" : " [hot]") + " - " + get_price() + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        return get_price() - (get_price() * percent / 100.0);
    }
}
