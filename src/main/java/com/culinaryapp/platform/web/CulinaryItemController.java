package com.culinaryapp.platform.web;

import com.culinaryapp.platform.businesslogic.CulinaryItemManagementService;
import com.culinaryapp.platform.models.CulinaryItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for managing culinary items (products).
 * Handles CRUD operations for the product catalog.
 * 
 * @author Manish Singh Chouhan
 */
@Controller
@RequestMapping("/items")
public class CulinaryItemController {

    private final CulinaryItemManagementService itemManagementService;

    @Autowired
    public CulinaryItemController(CulinaryItemManagementService itemManagementService) {
        this.itemManagementService = itemManagementService;
    }

    /**
     * Process adding a new culinary item.
     * @param item the item to add
     * @return redirect to management dashboard
     */
    @PostMapping("/create-new")
    public String processAddNewItem(@ModelAttribute CulinaryItem item) {
        System.out.println("Adding new culinary item: " + item);
        itemManagementService.addNewCulinaryItem(item);
        return "redirect:/management/dashboard";
    }

    /**
     * Process item update.
     * @param item the updated item data
     * @param itemId the ID of the item
     * @return redirect to management dashboard
     */
    @GetMapping("/save-update/{itemId}")
    public String processItemUpdate(
        @ModelAttribute CulinaryItem item,
        @PathVariable("itemId") Long itemId
    ) {
        item.setItemId(itemId);
        itemManagementService.updateCulinaryItem(item);
        return "redirect:/management/dashboard";
    }

    /**
     * Delete an item from the catalog.
     * @param itemId the ID of the item to delete
     * @return redirect to management dashboard
     */
    @GetMapping("/remove/{itemId}")
    public String processItemDeletion(@PathVariable("itemId") Long itemId) {
        itemManagementService.removeCulinaryItem(itemId);
        return "redirect:/management/dashboard";
    }
}
