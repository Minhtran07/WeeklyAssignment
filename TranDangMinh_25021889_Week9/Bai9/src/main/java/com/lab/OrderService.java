package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service for processing customer orders.
 * Demonstrates professional SLF4J logging with parameterized messages.
 */
public class OrderService {

    // Logger được khai báo static final - không tốn bộ nhớ khi khởi tạo nhiều instance
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    /**
     * Processes a new order.
     *
     * @param orderId  unique order identifier
     * @param product  product name
     * @param quantity number of items (must be > 0)
     * @param price    unit price (must be > 0)
     * @return total cost
     */
    public double processOrder(String orderId, String product, int quantity, double price) {
        // INFO: mốc nghiệp vụ quan trọng - bắt đầu xử lý đơn hàng
        logger.info("Processing order: id={}, product={}, qty={}, price={}",
                orderId, product, quantity, price);

        // Validate input
        if (quantity <= 0) {
            // ERROR: vi phạm quy tắc nghiệp vụ không thể phục hồi
            logger.error("Invalid quantity for order {}: quantity={}", orderId, quantity);
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (price <= 0) {
            logger.error("Invalid price for order {}: price={}", orderId, price);
            throw new IllegalArgumentException("Price must be positive");
        }

        double total = quantity * price;

        // Parameterized logging - KHÔNG dùng string concatenation
        // ✅ logger.info("Total: {}", total);         ← chỉ format nếu INFO bật
        // ❌ logger.info("Total: " + total);          ← luôn tạo string, lãng phí
        logger.info("Order {} completed. Total: {} VND", orderId, total);

        return total;
    }

    /**
     * Cancels an existing order.
     *
     * @param orderId order to cancel
     * @param reason  cancellation reason
     */
    public void cancelOrder(String orderId, String reason) {
        // INFO: sự kiện nghiệp vụ - hủy đơn là bình thường, không phải lỗi
        logger.info("Order {} cancelled. Reason: {}", orderId, reason);
    }

    /**
     * Retrieves order by ID. Throws if not found.
     *
     * @param orderId order ID to find
     * @return simulated order data
     */
    public String getOrder(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            logger.error("getOrder called with null/blank orderId");
            throw new IllegalArgumentException("Order ID must not be blank");
        }
        // Giả lập database lookup
        String result = "Order[" + orderId + "]";
        logger.info("Retrieved order: {}", orderId);
        return result;
    }
}
