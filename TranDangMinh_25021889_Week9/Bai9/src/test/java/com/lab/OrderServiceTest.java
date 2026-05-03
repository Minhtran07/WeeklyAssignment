package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    OrderService service = new OrderService();

    @Test
    void testProcessOrder() {
        double total = service.processOrder("ORD001", "Laptop", 2, 15000000.0);
        assertEquals(30000000.0, total, 0.001);
    }

    @Test
    void testProcessOrderInvalidQty() {
        assertThrows(IllegalArgumentException.class,
            () -> service.processOrder("ORD002", "Mouse", 0, 200000.0));
    }

    @Test
    void testProcessOrderInvalidPrice() {
        assertThrows(IllegalArgumentException.class,
            () -> service.processOrder("ORD003", "Keyboard", 1, -100.0));
    }

    @Test
    void testCancelOrder() {
        // Không ném exception - cancel là hợp lệ
        assertDoesNotThrow(() -> service.cancelOrder("ORD004", "Customer request"));
    }

    @Test
    void testGetOrder() {
        String result = service.getOrder("ORD005");
        assertEquals("Order[ORD005]", result);
    }

    @Test
    void testGetOrderBlankId() {
        assertThrows(IllegalArgumentException.class, () -> service.getOrder(""));
    }
}
