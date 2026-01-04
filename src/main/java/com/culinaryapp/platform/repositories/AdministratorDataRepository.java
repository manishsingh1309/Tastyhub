package com.culinaryapp.platform.repositories;

import com.culinaryapp.platform.models.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Administrator entity operations.
 * Manages database operations for administrative users.
 * 
 * @author Manish Singh Chouhan
 */
@Repository
public interface AdministratorDataRepository extends JpaRepository<Administrator, Long> {

    /**
     * Find an administrator by email address.
     * @param administratorEmail the email to search for
     * @return Optional containing the administrator if found
     */
    Optional<Administrator> findByAdministratorEmail(String administratorEmail);

    /**
     * Authenticate an administrator with email and password.
     * @param administratorEmail the administrator's email
     * @param administratorPassword the administrator's password
     * @return Optional containing the administrator if credentials match
     */
    Optional<Administrator> findByAdministratorEmailAndAdministratorPassword(
        String administratorEmail,
        String administratorPassword
    );

    /**
     * Find all active administrators.
     * @param activeStatus the active status to filter by
     * @return List of active administrators
     */
    List<Administrator> findByActiveStatus(Boolean activeStatus);

    /**
     * Check if an administrator exists with the given email.
     * @param administratorEmail the email to check
     * @return true if administrator exists
     */
    boolean existsByAdministratorEmail(String administratorEmail);

    /**
     * Find administrators by role designation.
     * @param roleDesignation the role to filter by
     * @return List of administrators with the specified role
     */
    List<Administrator> findByRoleDesignation(String roleDesignation);

    /**
     * Find administrators by name containing search term.
     * @param namePart the partial name to search for
     * @return List of matching administrators
     */
    List<Administrator> findByAdministratorNameContainingIgnoreCase(String namePart);

    /**
     * Count all active administrators.
     * @return Number of active administrators
     */
    @Query("SELECT COUNT(a) FROM Administrator a WHERE a.activeStatus = true")
    Long countActiveAdministrators();

    /**
     * Find administrators who logged in recently.
     * @return List of administrators with recent login activity
     */
    @Query("SELECT a FROM Administrator a WHERE a.lastLoginTimestamp IS NOT NULL ORDER BY a.lastLoginTimestamp DESC")
    List<Administrator> findAdministratorsWithRecentActivity();
}
