package com.culinaryapp.platform.businesslogic;

import com.culinaryapp.platform.models.CulinaryItem;
import com.culinaryapp.platform.repositories.CulinaryItemDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class managing business logic for culinary items (products).
 * Handles item creation, updates, searches, and catalog management.
 * 
 * @author Manish Singh Chouhan
 */
@Service
@Transactional
public class CulinaryItemManagementService {

    private final CulinaryItemDataRepository culinaryItemRepository;

    @Autowired
    public CulinaryItemManagementService(CulinaryItemDataRepository culinaryItemRepository) {
        this.culinaryItemRepository = culinaryItemRepository;
    }

    /**
     * Add a new culinary item to the catalog.
     * @param item the item to add
     * @return the saved item with generated ID
     */
    public CulinaryItem addNewCulinaryItem(CulinaryItem item) {
        item.setCreatedTimestamp(LocalDateTime.now());
        item.setModifiedTimestamp(LocalDateTime.now());
        item.setAvailabilityStatus(true);
        return culinaryItemRepository.save(item);
    }

    /**
     * Retrieve all culinary items from the catalog.
     * @return List of all items
     */
    public List<CulinaryItem> retrieveAllCulinaryItems() {
        return culinaryItemRepository.findAll();
    }

    /**
     * Retrieve only available items.
     * @return List of available items
     */
    public List<CulinaryItem> retrieveAvailableItems() {
        return culinaryItemRepository.findByAvailabilityStatus(true);
    }

    /**
     * Find an item by its unique ID.
     * @param itemId the ID to search for
     * @return Optional containing the item if found
     */
    public Optional<CulinaryItem> findItemById(Long itemId) {
        return culinaryItemRepository.findById(itemId);
    }

    /**
     * Find an item by its name.
     * @param itemName the name to search for
     * @return Optional containing the item if found
     */
    public Optional<CulinaryItem> findItemByName(String itemName) {
        return culinaryItemRepository.findByItemName(itemName);
    }

    /**
     * Update an existing culinary item.
     * @param item the item with updated information
     * @return the updated item
     */
    public CulinaryItem updateCulinaryItem(CulinaryItem item) {
        if (!culinaryItemRepository.existsById(item.getItemId())) {
            throw new IllegalArgumentException(
                "Item with ID " + item.getItemId() + " does not exist"
            );
        }
        item.setModifiedTimestamp(LocalDateTime.now());
        return culinaryItemRepository.save(item);
    }

    /**
     * Remove an item from the catalog.
     * @param itemId the ID of the item to remove
     */
    public void removeCulinaryItem(Long itemId) {
        if (!culinaryItemRepository.existsById(itemId)) {
            throw new IllegalArgumentException(
                "Item with ID " + itemId + " does not exist"
            );
        }
        culinaryItemRepository.deleteById(itemId);
    }

    /**
     * Mark an item as unavailable without deleting it.
     * @param itemId the ID of the item to mark unavailable
     */
    public void markItemAsUnavailable(Long itemId) {
        CulinaryItem item = culinaryItemRepository.findById(itemId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Item with ID " + itemId + " not found"
            ));
        item.setAvailabilityStatus(false);
        item.setModifiedTimestamp(LocalDateTime.now());
        culinaryItemRepository.save(item);
    }

    /**
     * Search items by category.
     * @param category the category to filter by
     * @return List of items in the category
     */
    public List<CulinaryItem> findItemsByCategory(String category) {
        return culinaryItemRepository.findByCategory(category);
    }

    /**
     * Search items within a price range.
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return List of items within the range
     */
    public List<CulinaryItem> searchItemsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return culinaryItemRepository.findItemsInPriceRange(minPrice, maxPrice);
    }

    /**
     * Search items by name (partial match, case-insensitive).
     * @param searchTerm the search term
     * @return List of matching items
     */
    public List<CulinaryItem> searchItemsByName(String searchTerm) {
        return culinaryItemRepository.findByItemNameContainingIgnoreCase(searchTerm);
    }

    /**
     * Get items sorted by price (low to high).
     * @return List of items sorted by price ascending
     */
    public List<CulinaryItem> getItemsSortedByPriceLowToHigh() {
        return culinaryItemRepository.findAllByOrderByItemPriceAsc();
    }

    /**
     * Get items sorted by price (high to low).
     * @return List of items sorted by price descending
     */
    public List<CulinaryItem> getItemsSortedByPriceHighToLow() {
        return culinaryItemRepository.findAllByOrderByItemPriceDesc();
    }

    /**
     * Get all distinct categories.
     * @return List of unique categories
     */
    public List<String> getAllCategories() {
        return culinaryItemRepository.findAllDistinctCategories();
    }

    /**
     * Count items in a specific category.
     * @param category the category to count
     * @return Number of items in the category
     */
    public Long countItemsInCategory(String category) {
        return culinaryItemRepository.countItemsByCategory(category);
    }

    /**
     * Get available items by category.
     * @param category the category to filter by
     * @return List of available items in the category
     */
    public List<CulinaryItem> getAvailableItemsByCategory(String category) {
        return culinaryItemRepository.findAvailableItemsByCategory(category, true);
    }
}
