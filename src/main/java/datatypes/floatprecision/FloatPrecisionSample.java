package datatypes.floatprecision;

import java.math.BigDecimal;

/// # ***For quick calculations that don't need precision use float or double***
/// # ***For precision calculations, especially dealing with money, use BigDecimal***
public class FloatPrecisionSample {

    public static void main(String[] args) {
        showBadPractice();
        showBetterPracticeWithIntegers();
        showBestPracticeWithBigDecimal();
    }

    private static void showBadPractice() {
        double budgetUsd = 1.0;
        double itemPriceUsd = 0.1;

        System.out.println("Initial budget: " + budgetUsd);
        System.out.println("Item price: " + itemPriceUsd);
        System.out.println("Budget after buying 9 items: " + (budgetUsd - itemPriceUsd * 9));   // 0.09999999999999998
    }

    private static void showBetterPracticeWithIntegers() {
        // Transform into cents
        int budgetCents = 100;
        int itemPriceCents = 10;

        System.out.println("Initial budget: " + budgetCents);
        System.out.println("Item price: " + itemPriceCents);
        System.out.println("Budget after buying 9 items: " + (budgetCents - itemPriceCents * 9));
    }

    private static void showBestPracticeWithBigDecimal() {
        final BigDecimal budgetUsd = new BigDecimal("1.0");
        final BigDecimal itemPriceUsd = new BigDecimal("0.1");

        System.out.println("Initial budget: " + budgetUsd);
        System.out.println("Item price: " + itemPriceUsd);
        System.out.println("Budget after buying 9 items: " +
                budgetUsd.subtract(itemPriceUsd.multiply(BigDecimal.valueOf(9))));
    }
}
