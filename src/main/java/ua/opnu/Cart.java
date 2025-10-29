package ua.opnu;

public class Cart<T> {
    private T[] items;
    private int count;

    public Cart() {
        items = (T[]) new Object[10];
        count = 0;
    }

    public void addItem(T item) {
        if (count == items.length) {
            System.out.println("Cart is full");
            return;
        }
        items[count] = item;
        count++;
    }

    public int getCount() {
        return count;
    }

    public String printCart(java.util.function.Function<T, String> formatter) {
        String newString = "";
        for (int i = 0; i < count; i++) {
            newString+=formatter.apply(items[i])+"\n";
        }
        return newString;
    }
}
