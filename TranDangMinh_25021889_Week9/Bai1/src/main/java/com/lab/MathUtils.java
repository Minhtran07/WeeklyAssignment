package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class cung cấp các phép tính toán học cơ bản.
 * Sử dụng SLF4J + Logback thay vì System.out.println.
 */
public class MathUtils {

    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    /**
     * Tính tổng hai số.
     */
    public int add(int a, int b) {
        int result = a + b;
        logger.info("add({}, {}) = {}", a, b, result);
        return result;
    }

    /**
     * Tính hiệu hai số.
     */
    public int subtract(int a, int b) {
        int result = a - b;
        logger.info("subtract({}, {}) = {}", a, b, result);
        return result;
    }

    /**
     * Chia hai số. Ném IllegalArgumentException nếu divisor = 0.
     */
    public double divide(double dividend, double divisor) {
        if (divisor == 0) {
            logger.error("Division by zero attempted: dividend={}", dividend);
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        double result = dividend / divisor;
        logger.info("divide({}, {}) = {}", dividend, divisor, result);
        return result;
    }

    /**
     * Tìm giá trị lớn nhất trong mảng.
     */
    public int max(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            logger.error("max() called with null or empty array");
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int maxVal = numbers[0];
        for (int n : numbers) {
            if (n > maxVal) maxVal = n;
        }
        logger.info("max({} elements) = {}", numbers.length, maxVal);
        return maxVal;
    }
}
