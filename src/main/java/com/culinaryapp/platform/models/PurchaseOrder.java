package com.culinaryapp.platform.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing a purchase order placed by a customer.
 * Tracks order details, quantities, and relationships with customers.
 * 
 * @author Manish Singh Chouhan
 */
@Entity
@Table(name = "purchase_orders",
       indexes = {@Index(name = "idx_order_date", columnList = "order_placement_date")})
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_order_id")
    private Long purchaseOrderId;

    @NotBlank(message = "Item name is required")
    @Column(name = "ordered_item_name", nullable = false, length = 200)
    private String orderedItemName;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Min(value = 1, message = "Quantity must be at least 1")
    @Column(name = "ordered_quantity", nullable = false)
    private Integer orderedQuantity;

    @Column(name = "order_placement_date")
    private LocalDateTime orderPlacementDate;

    @Column(name = "total_order_amount", precision = 10, scale = 2)
    private BigDecimal totalOrderAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", length = 30)
    private OrderStatus orderStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_reference_id", nullable = false)
    private Customer customer;

    // Enum for order status
    public enum OrderStatus {
        PENDING,
        CONFIRMED,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }

    // Constructors
    public PurchaseOrder() {
        this.orderPlacementDate = LocalDateTime.now();
        this.orderStatus = OrderStatus.PENDING;
    }

    public PurchaseOrder(String orderedItemName, BigDecimal unitPrice, Integer orderedQuantity) {
        this();
        this.orderedItemName = orderedItemName;
        this.unitPrice = unitPrice;
        this.orderedQuantity = orderedQuantity;
        this.calculateTotalAmount();
    }

    // Business logic methods
    public void calculateTotalAmount() {
        if (this.unitPrice != null && this.orderedQuantity != null) {
            this.totalOrderAmount = this.unitPrice.multiply(
                BigDecimal.valueOf(this.orderedQuantity)
            );
        }
    }

    public void updateQuantity(Integer newQuantity) {
        this.orderedQuantity = newQuantity;
        this.calculateTotalAmount();
    }

    public boolean isPending() {
        return OrderStatus.PENDING.equals(this.orderStatus);
    }

    public void confirmOrder() {
        this.orderStatus = OrderStatus.CONFIRMED;
    }

    // Getters and Setters
    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public String getOrderedItemName() {
        return orderedItemName;
    }

    public void setOrderedItemName(String orderedItemName) {
        this.orderedItemName = orderedItemName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        this.calculateTotalAmount();
    }

    public Integer getOrderedQuantity() {
        return orderedQuantity;
    }

    public void setOrderedQuantity(Integer orderedQuantity) {
        this.orderedQuantity = orderedQuantity;
        this.calculateTotalAmount();
    }

    public LocalDateTime getOrderPlacementDate() {
        return orderPlacementDate;
    }

    public void setOrderPlacementDate(LocalDateTime orderPlacementDate) {
        this.orderPlacementDate = orderPlacementDate;
    }

    public BigDecimal getTotalOrderAmount() {
        return totalOrderAmount;
    }

    public void setTotalOrderAmount(BigDecimal totalOrderAmount) {
        this.totalOrderAmount = totalOrderAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PurchaseOrder)) return false;
        PurchaseOrder that = (PurchaseOrder) o;
        return Objects.equals(purchaseOrderId, that.purchaseOrderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(purchaseOrderId);
    }

    @Override
    public String toString() {
        return "PurchaseOrder{" +
                "purchaseOrderId=" + purchaseOrderId +
                ", orderedItemName='" + orderedItemName + '\'' +
                ", unitPrice=" + unitPrice +
                ", orderedQuantity=" + orderedQuantity +
                ", totalOrderAmount=" + totalOrderAmount +
                ", orderStatus=" + orderStatus +
                ", orderPlacementDate=" + orderPlacementDate +
                '}';
    }
}
