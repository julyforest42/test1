package ua.opnu;

public abstract class Product {
    private String name;
    private double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void set_name(String name) {
        this.name = name;
    }
    public void set_price(double price) {
        this.price = price;
    }
    public String get_name() {
        return name;
    }
    public double get_price() {
        return price;
    }

    public abstract String getInfo();
}
