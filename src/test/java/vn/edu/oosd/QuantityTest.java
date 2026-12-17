package vn.edu.oosd;

import org.junit.jupiter.api.Test;
import org.salespointframework.quantity.Quantity;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QuantityTest {
    @Test
    void combinesQuantities() {
        assertEquals(Quantity.of(5), Quantity.of(2).add(Quantity.of(3)));
    }
}
