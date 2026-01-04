package com.culinaryapp.platform.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing a culinary item in the product catalog.
 * Stores information about available food items for purchase.
 * 
 * @author Manish Singh Chouhan
 */
@Entity
@Table(name = "culinary_items",
       indexes = {@Index(name = "idx_item_name", columnList = "item_name")})
public class CulinaryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @NotBlank(message = "Item name is required")
    @Size(min = 2, max = 200, message = "Item name must be between 2 and 200 characters")
    @Column(name = "item_name", nullable = false, length = 200)
    private String itemName;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
    @Column(name = "item_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal itemPrice;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    @Column(name = "item_description", columnDefinition = "TEXT")
    private String itemDescription;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "availability_status", columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean availabilityStatus = true;

    @Column(name = "created_timestamp")
    private LocalDateTime createdTimestamp;

    @Column(name = "modified_timestamp")
    private LocalDateTime modifiedTimestamp;

    // Constructors
    public CulinaryItem() {
        this.createdTimestamp = LocalDateTime.now();
        this.modifiedTimestamp = LocalDateTime.now();
        this.availabilityStatus = true;
    }

    public CulinaryItem(String itemName, BigDecimal itemPrice, String itemDescription) {
        this();
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemDescription = itemDescription;
    }

    // Lifecycle callbacks
    @PreUpdate
    protected void onUpdate() {
        this.modifiedTimestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(BigDecimal itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(Boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public LocalDateTime getCreatedTimestamp() {
        return createdTimestamp;
    }

    public void setCreatedTimestamp(LocalDateTime createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }

    public LocalDateTime getModifiedTimestamp() {
        return modifiedTimestamp;
    }

    public void setModifiedTimestamp(LocalDateTime modifiedTimestamp) {
        this.modifiedTimestamp = modifiedTimestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CulinaryItem)) return false;
        CulinaryItem that = (CulinaryItem) o;
        return Objects.equals(itemId, that.itemId) &&
               Objects.equals(itemName, that.itemName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId, itemName);
    }

    @Override
    public String toString() {
        return "CulinaryItem{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", itemPrice=" + itemPrice +
                ", category='" + category + '\'' +
                ", availabilityStatus=" + availabilityStatus +
                '}';
    }
}
