package classes.visibility;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final List<String> items;
    private BigDecimal total;

    public ShoppingCart() {
        this.items = new ArrayList<>();
        this.total = BigDecimal.ZERO;
    }

    void addItem(String item, BigDecimal price) {
        if (!isValidPrice(price)) {
            throw new IllegalArgumentException("Invalid negative price");
        }
        this.items.add(item);
        this.total = this.total.add(price);
    }

    void displayItems() {
        System.out.println("Items in the shopping card:");
        for (String item : this.items) {
            System.out.println(item);
        }
    }

    private boolean isValidPrice(BigDecimal price) {
        return price.compareTo(BigDecimal.ZERO) > 0;
    }
}
