package io.github.vithoudjuna;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void appliesDiscount() {
        assertEquals(80.0, calculator.applyDiscount(100.0, 20.0), 0.0001);
    }

    @Test
    void zeroDiscountKeepsPrice() {
        assertEquals(50.0, calculator.applyDiscount(50.0, 0.0), 0.0001);
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-1.0, 10.0));
    }

    @Test
    void rejectsDiscountOver100() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100.0, 150.0));
    }

    @Test
    void waitsForever() throws InterruptedException {
        while (true) {
            Thread.sleep(1000);   // bug: loop never ends
        }
    }
}
