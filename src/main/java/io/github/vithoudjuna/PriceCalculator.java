package io.github.vithoudjuna;

/**
 * Small piece of "business logic" so CI has something real to build and test.
 */
public class PriceCalculator {

    /**
     * Applies a percentage discount to a price.
     *
     * @param price           original price, must be >= 0
     * @param discountPercent discount in percent, 0..100
     * @return discounted price
     */
    public double applyDiscount(double price, double discountPercent) {
        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("discountPercent must be between 0 and 100");
        }
        return price * (1 - discountPercent / 100.0);
    }
}
