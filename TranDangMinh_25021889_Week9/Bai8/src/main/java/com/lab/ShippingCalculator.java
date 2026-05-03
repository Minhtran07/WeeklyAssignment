package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Calculates shipping cost based on weight and service type. */
public class ShippingCalculator {

    private static final Logger logger = LoggerFactory.getLogger(ShippingCalculator.class);

    /**
     * Calculates shipping fee.
     *
     * @param weight weight in kg (must be > 0)
     * @param type "EXPRESS" or "STANDARD"
     * @return shipping fee in VND
     */
    public double calculate(double weight, String type) {
        if (weight <= 0) {
            logger.error("Invalid weight: {}", weight);
            throw new IllegalArgumentException("Weight must be positive");
        }
        double fee;
        if ("EXPRESS".equals(type)) {
            fee = weight * 5000 + 20000;
        } else if ("STANDARD".equals(type)) {
            fee = weight * 3000;
        } else {
            logger.error("Unknown shipping type: {}", type);
            throw new IllegalArgumentException("Unknown type: " + type);
        }
        logger.info("Shipping: weight={} kg, type={}, fee={} VND", weight, type, fee);
        return fee;
    }
}
