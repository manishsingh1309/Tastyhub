package com.culinaryapp.platform.businesslogic;

import com.culinaryapp.platform.models.Administrator;
import com.culinaryapp.platform.repositories.AdministratorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing administrator operations.
 * Handles admin authentication, account management, and role assignments.
 * 
 * @author Manish Singh Chouhan
 */
@Service
@Transactional
public class AdministratorManagementService {

    private final AdministratorDataRepository administratorRepository;

    @Autowired
    public AdministratorManagementService(AdministratorDataRepository administratorRepository) {
        this.administratorRepository = administratorRepository;
    }

    /**
     * Register a new administrator in the system.
     * @param administrator the administrator to register
     * @return the registered administrator
     * @throws IllegalArgumentException if email already exists
     */
    public Administrator registerNewAdministrator(Administrator administrator) {
        if (administratorRepository.existsByAdministratorEmail(
            administrator.getAdministratorEmail())) {
            throw new IllegalArgumentException(
                "An administrator with email " + 
                administrator.getAdministratorEmail() + " already exists"
            );
        }
        administrator.setAccountCreationDate(LocalDateTime.now());
        administrator.setActiveStatus(true);
        if (administrator.getRoleDesignation() == null) {
            administrator.setRoleDesignation("ADMIN");
        }
        return administratorRepository.save(administrator);
    }

    /**
     * Authenticate an administrator with credentials.
     * @param emailAddress the administrator's email
     * @param password the administrator's password
     * @return Optional containing authenticated administrator
     */
    public Optional<Administrator> authenticateAdministrator(
        String emailAddress, 
        String password
    ) {
        Optional<Administrator> adminOpt = administratorRepository
            .findByAdministratorEmailAndAdministratorPassword(emailAddress, password);
        
        adminOpt.ifPresent(admin -> {
            admin.updateLastLogin();
            administratorRepository.save(admin);
        });
        
        return adminOpt;
    }

    /**
     * Retrieve all administrators from the system.
     * @return List of all administrators
     */
    public List<Administrator> retrieveAllAdministrators() {
        return administratorRepository.findAll();
    }

    /**
     * Retrieve only active administrators.
     * @return List of active administrators
     */
    public List<Administrator> retrieveActiveAdministrators() {
        return administratorRepository.findByActiveStatus(true);
    }

    /**
     * Find an administrator by their unique ID.
     * @param administratorId the ID to search for
     * @return Optional containing the administrator if found
     */
    public Optional<Administrator> findAdministratorById(Long administratorId) {
        return administratorRepository.findById(administratorId);
    }

    /**
     * Find an administrator by email address.
     * @param emailAddress the email to search for
     * @return Optional containing the administrator if found
     */
    public Optional<Administrator> findAdministratorByEmail(String emailAddress) {
        return administratorRepository.findByAdministratorEmail(emailAddress);
    }

    /**
     * Update an existing administrator's information.
     * @param administrator the administrator with updated information
     * @return the updated administrator
     */
    public Administrator updateAdministratorProfile(Administrator administrator) {
        if (!administratorRepository.existsById(administrator.getAdministratorId())) {
            throw new IllegalArgumentException(
                "Administrator with ID " + administrator.getAdministratorId() + 
                " does not exist"
            );
        }
        return administratorRepository.save(administrator);
    }

    /**
     * Deactivate an administrator account.
     * @param administratorId the ID of the administrator to deactivate
     */
    public void deactivateAdministratorAccount(Long administratorId) {
        Administrator administrator = administratorRepository.findById(administratorId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Administrator with ID " + administratorId + " not found"
            ));
        administrator.setActiveStatus(false);
        administratorRepository.save(administrator);
    }

    /**
     * Permanently remove an administrator from the system.
     * @param administratorId the ID of the administrator to remove
     */
    public void removeAdministratorPermanently(Long administratorId) {
        if (!administratorRepository.existsById(administratorId)) {
            throw new IllegalArgumentException(
                "Administrator with ID " + administratorId + " does not exist"
            );
        }
        administratorRepository.deleteById(administratorId);
    }

    /**
     * Search administrators by name.
     * @param nameFragment the partial name to search for
     * @return List of matching administrators
     */
    public List<Administrator> searchAdministratorsByName(String nameFragment) {
        return administratorRepository
            .findByAdministratorNameContainingIgnoreCase(nameFragment);
    }

    /**
     * Find administrators by role designation.
     * @param role the role to filter by
     * @return List of administrators with the specified role
     */
    public List<Administrator> findAdministratorsByRole(String role) {
        return administratorRepository.findByRoleDesignation(role);
    }

    /**
     * Get count of active administrators.
     * @return Number of active administrators
     */
    public Long getActiveAdministratorCount() {
        return administratorRepository.countActiveAdministrators();
    }

    /**
     * Get administrators with recent login activity.
     * @return List of administrators sorted by recent login
     */
    public List<Administrator> getAdministratorsWithRecentActivity() {
        return administratorRepository.findAdministratorsWithRecentActivity();
    }

    /**
     * Check if an email is already registered.
     * @param emailAddress the email to check
     * @return true if email is already in use
     */
    public boolean isEmailRegistered(String emailAddress) {
        return administratorRepository.existsByAdministratorEmail(emailAddress);
    }
}
