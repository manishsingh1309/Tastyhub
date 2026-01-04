package com.culinaryapp.platform.web;

import com.culinaryapp.platform.businesslogic.*;
import com.culinaryapp.platform.dto.AdministratorLoginCredentials;
import com.culinaryapp.platform.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller handling administrative operations and management functions.
 * Manages administrators, customers, items, and orders with admin privileges.
 * 
 * @author Manish Singh Chouhan
 */
@Controller
@RequestMapping("/management")
public class AdministrationController {

    private final CustomerManagementService customerService;
    private final AdministratorManagementService administratorService;
    private final CulinaryItemManagementService itemService;
    private final PurchaseOrderManagementService orderService;

    @Autowired
    public AdministrationController(
        CustomerManagementService customerService,
        AdministratorManagementService administratorService,
        CulinaryItemManagementService itemService,
        PurchaseOrderManagementService orderService
    ) {
        this.customerService = customerService;
        this.administratorService = administratorService;
        this.itemService = itemService;
        this.orderService = orderService;
    }

    /**
     * Process administrator login.
     * @param loginCredentials the login credentials
     * @param model the model for error handling
     * @return redirect to admin dashboard or back to login
     */
    @PostMapping("/admin-authenticate")
    public String processAdministratorLogin(
        @ModelAttribute("adminLogin") AdministratorLoginCredentials loginCredentials,
        Model model
    ) {
        Optional<Administrator> adminOpt = administratorService.authenticateAdministrator(
            loginCredentials.getEmailAddress(),
            loginCredentials.getPassword()
        );

        if (adminOpt.isPresent()) {
            return "redirect:/management/dashboard";
        } else {
            model.addAttribute("error", "Authentication failed. Invalid credentials provided.");
            return "Login";
        }
    }

    /**
     * Display the main administrative dashboard.
     * @param model the model to add attributes to
     * @return admin dashboard view name
     */
    @GetMapping("/dashboard")
    public String displayAdministrativeDashboard(Model model) {
        List<Customer> allCustomers = customerService.retrieveAllCustomers();
        List<Administrator> allAdmins = administratorService.retrieveAllAdministrators();
        List<CulinaryItem> allItems = itemService.retrieveAllCulinaryItems();
        List<PurchaseOrder> allOrders = orderService.retrieveAllPurchaseOrders();

        model.addAttribute("users", allCustomers);
        model.addAttribute("admins", allAdmins);
        model.addAttribute("products", allItems);
        model.addAttribute("orders", allOrders);
        model.addAttribute("pageTitle", "Administrative Dashboard");

        return "Admin_Page";
    }

    // ========== Administrator Management ==========

    /**
     * Show form to add new administrator.
     * @return add admin form view
     */
    @GetMapping("/admin/create-new")
    public String showAddAdministratorForm() {
        return "Add_Admin";
    }

    /**
     * Process adding a new administrator.
     * @param administrator the administrator to add
     * @param redirectAttributes for flash messages
     * @return redirect to dashboard
     */
    @PostMapping("/admin/register-new")
    public String processAddAdministrator(
        @ModelAttribute Administrator administrator,
        RedirectAttributes redirectAttributes
    ) {
        try {
            administratorService.registerNewAdministrator(administrator);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Administrator registered successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to register administrator: " + e.getMessage());
        }
        return "redirect:/management/dashboard";
    }

    /**
     * Show form to update an administrator.
     * @param administratorId the ID of the administrator
     * @param model the model to add attributes to
     * @return update admin form view
     */
    @GetMapping("/admin/modify/{administratorId}")
    public String showUpdateAdministratorForm(
        @PathVariable("administratorId") Long administratorId,
        Model model
    ) {
        Optional<Administrator> adminOpt = administratorService.findAdministratorById(administratorId);
        if (adminOpt.isPresent()) {
            model.addAttribute("admin", adminOpt.get());
            return "Update_Admin";
        }
        return "redirect:/management/dashboard";
    }

    /**
     * Process administrator update.
     * @param administrator the updated administrator data
     * @param administratorId the ID of the administrator
     * @return redirect to dashboard
     */
    @GetMapping("/admin/save-changes/{administratorId}")
    public String processUpdateAdministrator(
        @ModelAttribute Administrator administrator,
        @PathVariable("administratorId") Long administratorId
    ) {
        administrator.setAdministratorId(administratorId);
        administratorService.updateAdministratorProfile(administrator);
        return "redirect:/management/dashboard";
    }

    /**
     * Delete an administrator.
     * @param administratorId the ID of the administrator to delete
     * @return redirect to dashboard
     */
    @GetMapping("/admin/remove/{administratorId}")
    public String processDeleteAdministrator(@PathVariable("administratorId") Long administratorId) {
        administratorService.removeAdministratorPermanently(administratorId);
        return "redirect:/management/dashboard";
    }

    // ========== Customer Management ==========

    /**
     * Show form to add new customer.
     * @return add customer form view
     */
    @GetMapping("/customer/add-new")
    public String showAddCustomerForm() {
        return "Add_User";
    }

    /**
     * Process adding a new customer.
     * @param customer the customer to add
     * @return redirect to dashboard
     */
    @PostMapping("/customer/register")
    public String processAddCustomer(@ModelAttribute Customer customer) {
        customerService.registerNewCustomer(customer);
        return "redirect:/management/dashboard";
    }

    /**
     * Show form to update a customer.
     * @param customerId the ID of the customer
     * @param model the model to add attributes to
     * @return update customer form view
     */
    @GetMapping("/customer/edit/{customerId}")
    public String showUpdateCustomerForm(
        @PathVariable("customerId") Long customerId,
        Model model
    ) {
        Optional<Customer> customerOpt = customerService.findCustomerById(customerId);
        if (customerOpt.isPresent()) {
            model.addAttribute("user", customerOpt.get());
            return "Update_User";
        }
        return "redirect:/management/dashboard";
    }

    /**
     * Process customer update.
     * @param customer the updated customer data
     * @param customerId the ID of the customer
     * @return redirect to dashboard
     */
    @GetMapping("/customer/update/{customerId}")
    public String processUpdateCustomer(
        @ModelAttribute Customer customer,
        @PathVariable("customerId") Long customerId
    ) {
        customer.setCustomerId(customerId);
        customerService.updateCustomerProfile(customer);
        return "redirect:/management/dashboard";
    }

    /**
     * Delete a customer.
     * @param customerId the ID of the customer to delete
     * @return redirect to dashboard
     */
    @GetMapping("/customer/delete/{customerId}")
    public String processDeleteCustomer(@PathVariable("customerId") Long customerId) {
        customerService.removeCustomerPermanently(customerId);
        return "redirect:/management/dashboard";
    }

    // ========== Item/Product Management ==========

    /**
     * Show form to add new culinary item.
     * @return add item form view
     */
    @GetMapping("/items/add-new")
    public String showAddItemForm() {
        return "Add_Product";
    }

    /**
     * Show form to update an item.
     * @param itemId the ID of the item
     * @param model the model to add attributes to
     * @return update item form view
     */
    @GetMapping("/items/edit/{itemId}")
    public String showUpdateItemForm(
        @PathVariable("itemId") Long itemId,
        Model model
    ) {
        Optional<CulinaryItem> itemOpt = itemService.findItemById(itemId);
        if (itemOpt.isPresent()) {
            model.addAttribute("product", itemOpt.get());
            return "Update_Product";
        }
        return "redirect:/management/dashboard";
    }
}
