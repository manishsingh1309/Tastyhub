package com.culinaryapp.platform.web;

import com.culinaryapp.platform.businesslogic.CustomerManagementService;
import com.culinaryapp.platform.models.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * Controller handling customer-specific operations.
 * Manages customer registration, profile updates, and account management.
 * 
 * @author Manish Singh Chouhan
 */
@Controller
@RequestMapping("/customer")
public class CustomerOperationsController {

    private final CustomerManagementService customerManagementService;

    @Autowired
    public CustomerOperationsController(CustomerManagementService customerManagementService) {
        this.customerManagementService = customerManagementService;
    }

    /**
     * Process new customer registration.
     * @param customer the customer details
     * @return redirect to management dashboard
     */
    @PostMapping("/complete-registration")
    public String processCustomerRegistration(@ModelAttribute Customer customer) {
        System.out.println("Registering new customer: " + customer);
        customerManagementService.registerNewCustomer(customer);
        return "redirect:/management/dashboard";
    }

    /**
     * Update customer profile information.
     * @param customer the updated customer data
     * @param customerId the ID of the customer
     * @return redirect to management dashboard
     */
    @GetMapping("/profile/save/{customerId}")
    public String processCustomerProfileUpdate(
        @ModelAttribute Customer customer,
        @PathVariable("customerId") Long customerId
    ) {
        customer.setCustomerId(customerId);
        customerManagementService.updateCustomerProfile(customer);
        return "redirect:/management/dashboard";
    }

    /**
     * Permanently remove a customer account.
     * @param customerId the ID of the customer to remove
     * @return redirect to management dashboard
     */
    @GetMapping("/account/terminate/{customerId}")
    public String processCustomerAccountTermination(@PathVariable("customerId") Long customerId) {
        customerManagementService.removeCustomerPermanently(customerId);
        return "redirect:/management/dashboard";
    }
}
