package ua.opnu;

public class Pizza extends Product implements Discountable {
    private String size;

    Pizza(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    @Override
    public String getInfo() {
        return get_name() + " (" + size + ") - " + get_price() + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        return get_price() - (get_price() * percent / 100.0);
    }
}
