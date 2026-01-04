package com.culinaryapp.platform.businesslogic;

import com.culinaryapp.platform.models.PurchaseOrder;
import com.culinaryapp.platform.models.Customer;
import com.culinaryapp.platform.repositories.PurchaseOrderDataRepository;
import com.culinaryapp.platform.repositories.CustomerDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing purchase order operations.
 * Handles order creation, updates, tracking, and analytics.
 * 
 * @author Manish Singh Chouhan
 */
@Service
@Transactional
public class PurchaseOrderManagementService {

    private final PurchaseOrderDataRepository purchaseOrderRepository;
    private final CustomerDataRepository customerRepository;

    @Autowired
    public PurchaseOrderManagementService(
        PurchaseOrderDataRepository purchaseOrderRepository,
        CustomerDataRepository customerRepository
    ) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.customerRepository = customerRepository;
    }

    /**
     * Create a new purchase order for a customer.
     * @param order the order to create
     * @param customerId the ID of the customer placing the order
     * @return the created order with generated ID
     */
    public PurchaseOrder createNewPurchaseOrder(PurchaseOrder order, Long customerId) {
        Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Customer with ID " + customerId + " not found"
            ));
        
        order.setCustomer(customer);
        order.setOrderPlacementDate(LocalDateTime.now());
        order.setOrderStatus(PurchaseOrder.OrderStatus.PENDING);
        order.calculateTotalAmount();
        
        return purchaseOrderRepository.save(order);
    }

    /**
     * Retrieve all purchase orders from the system.
     * @return List of all orders
     */
    public List<PurchaseOrder> retrieveAllPurchaseOrders() {
        return purchaseOrderRepository.findAll();
    }

    /**
     * Find an order by its unique ID.
     * @param orderId the ID to search for
     * @return Optional containing the order if found
     */
    public Optional<PurchaseOrder> findOrderById(Long orderId) {
        return purchaseOrderRepository.findById(orderId);
    }

    /**
     * Retrieve all orders for a specific customer.
     * @param customerId the customer's ID
     * @return List of orders belonging to the customer
     */
    public List<PurchaseOrder> findOrdersByCustomerId(Long customerId) {
        return purchaseOrderRepository.findOrdersByCustomerId(customerId);
    }

    /**
     * Find orders by status.
     * @param status the order status to filter by
     * @return List of orders with the specified status
     */
    public List<PurchaseOrder> findOrdersByStatus(PurchaseOrder.OrderStatus status) {
        return purchaseOrderRepository.findByOrderStatus(status);
    }

    /**
     * Update an existing purchase order.
     * @param order the order with updated information
     * @return the updated order
     */
    public PurchaseOrder updatePurchaseOrder(PurchaseOrder order) {
        if (!purchaseOrderRepository.existsById(order.getPurchaseOrderId())) {
            throw new IllegalArgumentException(
                "Order with ID " + order.getPurchaseOrderId() + " does not exist"
            );
        }
        order.calculateTotalAmount();
        return purchaseOrderRepository.save(order);
    }

    /**
     * Change the status of an order.
     * @param orderId the ID of the order
     * @param newStatus the new status to set
     * @return the updated order
     */
    public PurchaseOrder changeOrderStatus(Long orderId, PurchaseOrder.OrderStatus newStatus) {
        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Order with ID " + orderId + " not found"
            ));
        order.setOrderStatus(newStatus);
        return purchaseOrderRepository.save(order);
    }

    /**
     * Cancel a purchase order.
     * @param orderId the ID of the order to cancel
     */
    public void cancelPurchaseOrder(Long orderId) {
        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Order with ID " + orderId + " not found"
            ));
        order.setOrderStatus(PurchaseOrder.OrderStatus.CANCELLED);
        purchaseOrderRepository.save(order);
    }

    /**
     * Delete an order permanently.
     * @param orderId the ID of the order to delete
     */
    public void deletePurchaseOrder(Long orderId) {
        if (!purchaseOrderRepository.existsById(orderId)) {
            throw new IllegalArgumentException(
                "Order with ID " + orderId + " does not exist"
            );
        }
        purchaseOrderRepository.deleteById(orderId);
    }

    /**
     * Find orders placed within a date range.
     * @param startDate the start date
     * @param endDate the end date
     * @return List of orders within the range
     */
    public List<PurchaseOrder> findOrdersInDateRange(
        LocalDateTime startDate, 
        LocalDateTime endDate
    ) {
        return purchaseOrderRepository.findOrdersInDateRange(startDate, endDate);
    }

    /**
     * Find orders above a certain amount.
     * @param amount the minimum order amount
     * @return List of high-value orders
     */
    public List<PurchaseOrder> findHighValueOrders(BigDecimal amount) {
        return purchaseOrderRepository.findOrdersAboveAmount(amount);
    }

    /**
     * Search orders by item name.
     * @param itemName the name of the ordered item
     * @return List of orders for the item
     */
    public List<PurchaseOrder> searchOrdersByItemName(String itemName) {
        return purchaseOrderRepository.findByOrderedItemNameContainingIgnoreCase(itemName);
    }

    /**
     * Calculate total revenue from all orders.
     * @return Total revenue amount
     */
    public BigDecimal calculateTotalRevenue() {
        BigDecimal total = purchaseOrderRepository.calculateTotalRevenue();
        return total != null ? total : BigDecimal.ZERO;
    }

    /**
     * Calculate total spending for a customer.
     * @param customerId the customer's ID
     * @return Total amount spent by the customer
     */
    public BigDecimal calculateCustomerTotalSpending(Long customerId) {
        BigDecimal total = purchaseOrderRepository
            .calculateCustomerTotalSpending(customerId);
        return total != null ? total : BigDecimal.ZERO;
    }

    /**
     * Count orders by status.
     * @param status the status to count
     * @return Number of orders with the status
     */
    public Long countOrdersByStatus(PurchaseOrder.OrderStatus status) {
        return purchaseOrderRepository.countOrdersByStatus(status);
    }

    /**
     * Get recent orders from the last N days.
     * @param daysAgo number of days to look back
     * @return List of recent orders
     */
    public List<PurchaseOrder> getRecentOrders(int daysAgo) {
        LocalDateTime dateThreshold = LocalDateTime.now().minusDays(daysAgo);
        return purchaseOrderRepository.findRecentOrders(dateThreshold);
    }

    /**
     * Get top selling items based on order history.
     * @return List of top selling items with quantities
     */
    public List<Object[]> getTopSellingItems() {
        return purchaseOrderRepository.findTopSellingItems();
    }
}
