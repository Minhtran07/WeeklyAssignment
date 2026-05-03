package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Main entry point for the Shipping Calculator application. */
public class ShippingApp {

    private static final Logger logger = LoggerFactory.getLogger(ShippingApp.class);

    /** Starts the application. */
    public static void main(String[] args) {
        logger.info("=== Shipping Calculator started ===");
        ShippingCalculator calc = new ShippingCalculator();

        System.out.println("=== Shipping Fee Calculator ===");
        System.out.printf("STANDARD 5kg: %.0f VND%n", calc.calculate(5, "STANDARD"));
        System.out.printf("EXPRESS  5kg: %.0f VND%n", calc.calculate(5, "EXPRESS"));
        System.out.printf("STANDARD 10kg: %.0f VND%n", calc.calculate(10, "STANDARD"));

        logger.info("=== Shipping Calculator finished ===");
    }
}
