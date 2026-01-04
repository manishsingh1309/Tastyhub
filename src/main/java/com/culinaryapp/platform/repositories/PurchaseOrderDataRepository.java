package com.culinaryapp.platform.repositories;

import com.culinaryapp.platform.models.PurchaseOrder;
import com.culinaryapp.platform.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for PurchaseOrder entity operations.
 * Handles database operations for order management.
 * 
 * @author Manish Singh Chouhan
 */
@Repository
public interface PurchaseOrderDataRepository extends JpaRepository<PurchaseOrder, Long> {

    /**
     * Find all orders for a specific customer.
     * @param customer the customer to find orders for
     * @return List of orders belonging to the customer
     */
    List<PurchaseOrder> findByCustomer(Customer customer);

    /**
     * Find orders by customer ID.
     * @param customerId the ID of the customer
     * @return List of orders for the specified customer
     */
    @Query("SELECT po FROM PurchaseOrder po WHERE po.customer.customerId = :customerId")
    List<PurchaseOrder> findOrdersByCustomerId(@Param("customerId") Long customerId);

    /**
     * Find orders by status.
     * @param orderStatus the status to filter by
     * @return List of orders with the specified status
     */
    List<PurchaseOrder> findByOrderStatus(PurchaseOrder.OrderStatus orderStatus);

    /**
     * Find orders placed within a date range.
     * @param startDate the start date
     * @param endDate the end date
     * @return List of orders within the date range
     */
    @Query("SELECT po FROM PurchaseOrder po WHERE po.orderPlacementDate BETWEEN :startDate AND :endDate")
    List<PurchaseOrder> findOrdersInDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    /**
     * Find orders with total amount greater than specified value.
     * @param amount the minimum order amount
     * @return List of orders exceeding the amount
     */
    @Query("SELECT po FROM PurchaseOrder po WHERE po.totalOrderAmount > :amount")
    List<PurchaseOrder> findOrdersAboveAmount(@Param("amount") BigDecimal amount);

    /**
     * Find orders by item name.
     * @param itemName the name of the ordered item
     * @return List of orders for the specified item
     */
    List<PurchaseOrder> findByOrderedItemNameContainingIgnoreCase(String itemName);

    /**
     * Calculate total revenue from all orders.
     * @return Total sum of all order amounts
     */
    @Query("SELECT SUM(po.totalOrderAmount) FROM PurchaseOrder po")
    BigDecimal calculateTotalRevenue();

    /**
     * Calculate total revenue for a specific customer.
     * @param customerId the customer ID
     * @return Total amount spent by the customer
     */
    @Query("SELECT SUM(po.totalOrderAmount) FROM PurchaseOrder po WHERE po.customer.customerId = :customerId")
    BigDecimal calculateCustomerTotalSpending(@Param("customerId") Long customerId);

    /**
     * Count orders by status.
     * @param orderStatus the status to count
     * @return Number of orders with the specified status
     */
    @Query("SELECT COUNT(po) FROM PurchaseOrder po WHERE po.orderStatus = :status")
    Long countOrdersByStatus(@Param("status") PurchaseOrder.OrderStatus orderStatus);

    /**
     * Find recent orders (last N days).
     * @param daysAgo the number of days to look back
     * @return List of recent orders
     */
    @Query("SELECT po FROM PurchaseOrder po WHERE po.orderPlacementDate >= :date ORDER BY po.orderPlacementDate DESC")
    List<PurchaseOrder> findRecentOrders(@Param("date") LocalDateTime daysAgo);

    /**
     * Find top selling items.
     * @return List of item names ordered by total quantity sold
     */
    @Query("SELECT po.orderedItemName, SUM(po.orderedQuantity) as total FROM PurchaseOrder po GROUP BY po.orderedItemName ORDER BY total DESC")
    List<Object[]> findTopSellingItems();
}
