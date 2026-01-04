package com.culinaryapp.platform.repositories;

import com.culinaryapp.platform.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Customer entity operations.
 * Provides CRUD operations and custom query methods for customer management.
 * 
 * @author Manish Singh Chouhan
 */
@Repository
public interface CustomerDataRepository extends JpaRepository<Customer, Long> {

    /**
     * Find a customer by their email address.
     * @param emailAddress the email to search for
     * @return Optional containing the customer if found
     */
    Optional<Customer> findByEmailAddress(String emailAddress);

    /**
     * Find a customer by email and password for authentication.
     * @param emailAddress the customer's email
     * @param accountPassword the customer's password
     * @return Optional containing the customer if credentials match
     */
    Optional<Customer> findByEmailAddressAndAccountPassword(
        String emailAddress, 
        String accountPassword
    );

    /**
     * Find all active customers.
     * @param isActive the active status to filter by
     * @return List of active customers
     */
    List<Customer> findByIsActive(Boolean isActive);

    /**
     * Check if a customer exists with the given email.
     * @param emailAddress the email to check
     * @return true if customer exists
     */
    boolean existsByEmailAddress(String emailAddress);

    /**
     * Find customers registered after a specific date.
     * @param date the registration date threshold
     * @return List of customers registered after the date
     */
    @Query("SELECT c FROM Customer c WHERE c.registrationDate > :date")
    List<Customer> findCustomersRegisteredAfter(@Param("date") LocalDateTime date);

    /**
     * Find customers by name containing a search term (case-insensitive).
     * @param namePart the partial name to search for
     * @return List of matching customers
     */
    List<Customer> findByFullNameContainingIgnoreCase(String namePart);

    /**
     * Count active customers.
     * @return Number of active customers
     */
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.isActive = true")
    Long countActiveCustomers();

    /**
     * Find customers with orders (having at least one purchase).
     * @return List of customers who have made purchases
     */
    @Query("SELECT DISTINCT c FROM Customer c JOIN c.purchaseOrders WHERE c.isActive = true")
    List<Customer> findCustomersWithOrders();
}
