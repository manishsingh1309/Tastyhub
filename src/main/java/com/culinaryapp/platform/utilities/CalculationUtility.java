package com.culinaryapp.platform.utilities;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Utility class for performing common calculations throughout the application.
 * Provides methods for order calculations, price conversions, and other utilities.
 * 
 * @author Manish Singh Chouhan
 */
public class CalculationUtility {

    private CalculationUtility() {
        // Private constructor to prevent instantiation
    }

    /**
     * Calculate the total price based on unit price and quantity.
     * @param unitPrice the price per unit
     * @param quantity the number of units
     * @return the total price
     */
    public static BigDecimal computeTotalPrice(BigDecimal unitPrice, Integer quantity) {
        if (unitPrice == null || quantity == null || quantity <= 0) {
            return BigDecimal.ZERO;
        }
        return unitPrice.multiply(BigDecimal.valueOf(quantity))
                       .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate the total price with legacy double support.
     * @param unitPrice the price per unit
     * @param quantity the number of units
     * @return the total price
     */
    public static double computeTotalPrice(double unitPrice, int quantity) {
        if (quantity <= 0) {
            return 0.0;
        }
        return Math.round(unitPrice * quantity * 100.0) / 100.0;
    }

    /**
     * Apply a discount percentage to a price.
     * @param originalPrice the original price
     * @param discountPercent the discount percentage (0-100)
     * @return the discounted price
     */
    public static BigDecimal applyDiscount(BigDecimal originalPrice, double discountPercent) {
        if (originalPrice == null || discountPercent < 0 || discountPercent > 100) {
            return originalPrice;
        }
        BigDecimal discountAmount = originalPrice.multiply(
            BigDecimal.valueOf(discountPercent / 100)
        );
        return originalPrice.subtract(discountAmount).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate tax amount on a price.
     * @param price the base price
     * @param taxRate the tax rate as a percentage
     * @return the tax amount
     */
    public static BigDecimal calculateTaxAmount(BigDecimal price, double taxRate) {
        if (price == null || taxRate < 0) {
            return BigDecimal.ZERO;
        }
        return price.multiply(BigDecimal.valueOf(taxRate / 100))
                   .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Format a BigDecimal price for display.
     * @param price the price to format
     * @return formatted price string
     */
    public static String formatPrice(BigDecimal price) {
        if (price == null) {
            return "₹0.00";
        }
        return "₹" + price.setScale(2, RoundingMode.HALF_UP).toString();
    }
}
