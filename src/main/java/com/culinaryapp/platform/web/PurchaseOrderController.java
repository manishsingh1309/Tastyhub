package com.culinaryapp.platform.web;

import com.culinaryapp.platform.businesslogic.*;
import com.culinaryapp.platform.dto.CustomerLoginCredentials;
import com.culinaryapp.platform.models.*;
import com.culinaryapp.platform.utilities.CalculationUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Controller handling purchase order operations.
 * Manages order placement, tracking, and customer purchases.
 * 
 * @author Manish Singh Chouhan
 */
@Controller
@RequestMapping("/orders")
public class PurchaseOrderController {

    private final PurchaseOrderManagementService orderManagementService;
    private final CustomerManagementService customerManagementService;
    private final CulinaryItemManagementService itemManagementService;
    
    // Session-based customer tracking
    private Customer currentActiveCustomer;

    @Autowired
    public PurchaseOrderController(
        PurchaseOrderManagementService orderManagementService,
        CustomerManagementService customerManagementService,
        CulinaryItemManagementService itemManagementService
    ) {
        this.orderManagementService = orderManagementService;
        this.customerManagementService = customerManagementService;
        this.itemManagementService = itemManagementService;
    }

    /**
     * Process customer login for purchasing.
     * @param loginCredentials the login credentials
     * @param model the model for data binding
     * @return purchase page or login page with error
     */
    @PostMapping("/customer-signin")
    public String processCustomerAuthentication(
        @ModelAttribute("userLogin") CustomerLoginCredentials loginCredentials,
        Model model
    ) {
        String emailAddress = loginCredentials.getEmailAddress();
        String password = loginCredentials.getPassword();

        Optional<Customer> customerOpt = customerManagementService
            .authenticateCustomer(emailAddress, password);

        if (customerOpt.isPresent()) {
            currentActiveCustomer = customerOpt.get();
            List<PurchaseOrder> customerOrders = orderManagementService
                .findOrdersByCustomerId(currentActiveCustomer.getCustomerId());
            
            model.addAttribute("orders", customerOrders);
            model.addAttribute("name", currentActiveCustomer.getFullName());
            model.addAttribute("pageTitle", "Purchase Items");
            return "BuyProduct";
        } else {
            model.addAttribute("error2", "Authentication failed. Please check your credentials.");
            return "Login";
        }
    }

    /**
     * Search for a product by name.
     * @param itemName the name of the item to search
     * @param model the model for data binding
     * @return purchase page with search results
     */
    @PostMapping("/item/search")
    public String searchItemForPurchase(
        @RequestParam("productName") String itemName,
        Model model
    ) {
        Optional<CulinaryItem> itemOpt = itemManagementService.findItemByName(itemName);

        if (itemOpt.isPresent()) {
            model.addAttribute("product", itemOpt.get());
        } else {
            model.addAttribute("message", 
                "Sorry! The requested item is currently unavailable.");
            model.addAttribute("product", null);
        }

        if (currentActiveCustomer != null) {
            List<PurchaseOrder> customerOrders = orderManagementService
                .findOrdersByCustomerId(currentActiveCustomer.getCustomerId());
            model.addAttribute("orders", customerOrders);
        }

        return "BuyProduct";
    }

    /**
     * Process new order placement.
     * @param purchaseOrder the order details
     * @param model the model for data binding
     * @return order confirmation page
     */
    @PostMapping("/item/place-order")
    public String processOrderPlacement(
        @ModelAttribute PurchaseOrder purchaseOrder,
        Model model
    ) {
        if (currentActiveCustomer == null) {
            return "redirect:/authenticate";
        }

        // Calculate total amount
        BigDecimal totalAmount = CalculationUtility.computeTotalPrice(
            purchaseOrder.getUnitPrice(),
            purchaseOrder.getOrderedQuantity()
        );

        purchaseOrder.setTotalOrderAmount(totalAmount);
        purchaseOrder.setCustomer(currentActiveCustomer);
        purchaseOrder.setOrderPlacementDate(LocalDateTime.now());
        purchaseOrder.setOrderStatus(PurchaseOrder.OrderStatus.CONFIRMED);

        orderManagementService.createNewPurchaseOrder(
            purchaseOrder, 
            currentActiveCustomer.getCustomerId()
        );

        model.addAttribute("amount", totalAmount);
        model.addAttribute("successMessage", "Your order has been placed successfully!");
        return "Order_success";
    }

    /**
     * Navigate back to purchase page.
     * @param model the model for data binding
     * @return purchase page
     */
    @GetMapping("/item/return-to-catalog")
    public String returnToPurchasePage(Model model) {
        if (currentActiveCustomer != null) {
            List<PurchaseOrder> customerOrders = orderManagementService
                .findOrdersByCustomerId(currentActiveCustomer.getCustomerId());
            model.addAttribute("orders", customerOrders);
            model.addAttribute("name", currentActiveCustomer.getFullName());
        }
        return "BuyProduct";
    }
}
