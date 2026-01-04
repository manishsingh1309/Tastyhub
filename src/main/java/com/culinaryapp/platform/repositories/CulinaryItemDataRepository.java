package com.culinaryapp.platform.repositories;

import com.culinaryapp.platform.models.CulinaryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for CulinaryItem entity operations.
 * Handles database operations for product catalog management.
 * 
 * @author Manish Singh Chouhan
 */
@Repository
public interface CulinaryItemDataRepository extends JpaRepository<CulinaryItem, Long> {

    /**
     * Find a culinary item by its name.
     * @param itemName the name of the item
     * @return Optional containing the item if found
     */
    Optional<CulinaryItem> findByItemName(String itemName);

    /**
     * Find all available items.
     * @param availabilityStatus the availability status to filter by
     * @return List of available items
     */
    List<CulinaryItem> findByAvailabilityStatus(Boolean availabilityStatus);

    /**
     * Find items by category.
     * @param category the category to filter by
     * @return List of items in the specified category
     */
    List<CulinaryItem> findByCategory(String category);

    /**
     * Find items within a price range.
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return List of items within the price range
     */
    @Query("SELECT ci FROM CulinaryItem ci WHERE ci.itemPrice BETWEEN :minPrice AND :maxPrice")
    List<CulinaryItem> findItemsInPriceRange(
        @Param("minPrice") BigDecimal minPrice,
        @Param("maxPrice") BigDecimal maxPrice
    );

    /**
     * Find items by name containing search term (case-insensitive).
     * @param searchTerm the search term
     * @return List of matching items
     */
    List<CulinaryItem> findByItemNameContainingIgnoreCase(String searchTerm);

    /**
     * Find available items by category.
     * @param category the category to search in
     * @param availabilityStatus the availability status
     * @return List of available items in category
     */
    @Query("SELECT ci FROM CulinaryItem ci WHERE ci.category = :category AND ci.availabilityStatus = :status")
    List<CulinaryItem> findAvailableItemsByCategory(
        @Param("category") String category,
        @Param("status") Boolean availabilityStatus
    );

    /**
     * Get items ordered by price (ascending).
     * @return List of items sorted by price
     */
    List<CulinaryItem> findAllByOrderByItemPriceAsc();

    /**
     * Get items ordered by price (descending).
     * @return List of items sorted by price descending
     */
    List<CulinaryItem> findAllByOrderByItemPriceDesc();

    /**
     * Count items by category.
     * @param category the category to count
     * @return Number of items in category
     */
    @Query("SELECT COUNT(ci) FROM CulinaryItem ci WHERE ci.category = :category")
    Long countItemsByCategory(@Param("category") String category);

    /**
     * Find all distinct categories.
     * @return List of unique categories
     */
    @Query("SELECT DISTINCT ci.category FROM CulinaryItem ci WHERE ci.category IS NOT NULL")
    List<String> findAllDistinctCategories();
}
