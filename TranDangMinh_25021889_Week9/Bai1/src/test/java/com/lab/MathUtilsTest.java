package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MathUtilsTest {

    MathUtils math = new MathUtils();

    @Test
    void testAdd() {
        assertEquals(5, math.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(1, math.subtract(4, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, math.divide(5, 2), 0.001);
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> math.divide(10, 0));
    }

    @Test
    void testMax() {
        assertEquals(9, math.max(new int[]{3, 9, 1, 5}));
    }

    @Test
    void testMaxEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> math.max(new int[]{}));
    }
}
