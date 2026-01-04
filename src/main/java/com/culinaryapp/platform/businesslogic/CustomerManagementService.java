package com.culinaryapp.platform.businesslogic;

import com.culinaryapp.platform.models.Customer;
import com.culinaryapp.platform.repositories.CustomerDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class providing business logic for customer management operations.
 * Implements customer registration, authentication, and profile management.
 * 
 * @author Manish Singh Chouhan
 */
@Service
@Transactional
public class CustomerManagementService {

    private final CustomerDataRepository customerDataRepository;

    @Autowired
    public CustomerManagementService(CustomerDataRepository customerDataRepository) {
        this.customerDataRepository = customerDataRepository;
    }

    /**
     * Register a new customer in the system.
     * @param customer the customer to register
     * @return the registered customer with generated ID
     * @throws IllegalArgumentException if email already exists
     */
    public Customer registerNewCustomer(Customer customer) {
        if (customerDataRepository.existsByEmailAddress(customer.getEmailAddress())) {
            throw new IllegalArgumentException(
                "A customer with email " + customer.getEmailAddress() + " already exists"
            );
        }
        customer.setRegistrationDate(LocalDateTime.now());
        customer.setIsActive(true);
        return customerDataRepository.save(customer);
    }

    /**
     * Authenticate a customer with email and password.
     * @param emailAddress the customer's email
     * @param password the customer's password
     * @return Optional containing authenticated customer
     */
    public Optional<Customer> authenticateCustomer(String emailAddress, String password) {
        return customerDataRepository.findByEmailAddressAndAccountPassword(
            emailAddress, 
            password
        );
    }

    /**
     * Retrieve all active customers from the database.
     * @return List of all active customers
     */
    public List<Customer> retrieveAllActiveCustomers() {
        return customerDataRepository.findByIsActive(true);
    }

    /**
     * Retrieve all customers including inactive ones.
     * @return List of all customers
     */
    public List<Customer> retrieveAllCustomers() {
        return customerDataRepository.findAll();
    }

    /**
     * Find a customer by their unique ID.
     * @param customerId the ID to search for
     * @return Optional containing the customer if found
     */
    public Optional<Customer> findCustomerById(Long customerId) {
        return customerDataRepository.findById(customerId);
    }

    /**
     * Find a customer by email address.
     * @param emailAddress the email to search for
     * @return Optional containing the customer if found
     */
    public Optional<Customer> findCustomerByEmail(String emailAddress) {
        return customerDataRepository.findByEmailAddress(emailAddress);
    }

    /**
     * Update an existing customer's information.
     * @param customer the customer with updated information
     * @return the updated customer
     */
    public Customer updateCustomerProfile(Customer customer) {
        if (!customerDataRepository.existsById(customer.getCustomerId())) {
            throw new IllegalArgumentException(
                "Customer with ID " + customer.getCustomerId() + " does not exist"
            );
        }
        return customerDataRepository.save(customer);
    }

    /**
     * Deactivate a customer account.
     * @param customerId the ID of the customer to deactivate
     */
    public void deactivateCustomerAccount(Long customerId) {
        Customer customer = customerDataRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Customer with ID " + customerId + " not found"
            ));
        customer.setIsActive(false);
        customerDataRepository.save(customer);
    }

    /**
     * Permanently delete a customer from the system.
     * @param customerId the ID of the customer to delete
     */
    public void removeCustomerPermanently(Long customerId) {
        if (!customerDataRepository.existsById(customerId)) {
            throw new IllegalArgumentException(
                "Customer with ID " + customerId + " does not exist"
            );
        }
        customerDataRepository.deleteById(customerId);
    }

    /**
     * Search for customers by name.
     * @param nameFragment the partial name to search for
     * @return List of customers matching the search criteria
     */
    public List<Customer> searchCustomersByName(String nameFragment) {
        return customerDataRepository.findByFullNameContainingIgnoreCase(nameFragment);
    }

    /**
     * Get count of all active customers.
     * @return Number of active customers
     */
    public Long getActiveCustomerCount() {
        return customerDataRepository.countActiveCustomers();
    }

    /**
     * Find customers who have placed orders.
     * @return List of customers with purchase history
     */
    public List<Customer> findCustomersWithPurchaseHistory() {
        return customerDataRepository.findCustomersWithOrders();
    }

    /**
     * Verify if email address is already registered.
     * @param emailAddress the email to check
     * @return true if email is already in use
     */
    public boolean isEmailAddressRegistered(String emailAddress) {
        return customerDataRepository.existsByEmailAddress(emailAddress);
    }
}
