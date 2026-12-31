package classes.visibility;

import java.math.BigDecimal;

public class VisibilitySample {

    static void main() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Toothbrush", BigDecimal.valueOf(10.0));
        cart.addItem("Comb", BigDecimal.valueOf(25.0));
        cart.displayItems();
    }
}
