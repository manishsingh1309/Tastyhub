package com.culinaryapp.platform.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing an administrative user with elevated privileges.
 * Manages platform operations and configurations.
 * 
 * @author Manish Singh Chouhan
 */
@Entity
@Table(name = "administrators",
       indexes = {@Index(name = "idx_admin_email", columnList = "administrator_email")})
public class Administrator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "administrator_id")
    private Long administratorId;

    @NotBlank(message = "Administrator name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(name = "administrator_name", nullable = false, length = 100)
    private String administratorName;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Column(name = "administrator_email", nullable = false, unique = true, length = 150)
    private String administratorEmail;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Column(name = "administrator_password", nullable = false)
    private String administratorPassword;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    @Column(name = "phone_number", length = 10)
    private String phoneNumber;

    @Column(name = "role_designation", length = 50)
    private String roleDesignation;

    @Column(name = "account_creation_date")
    private LocalDateTime accountCreationDate;

    @Column(name = "last_login_timestamp")
    private LocalDateTime lastLoginTimestamp;

    @Column(name = "active_status", columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean activeStatus = true;

    // Constructors
    public Administrator() {
        this.accountCreationDate = LocalDateTime.now();
        this.activeStatus = true;
        this.roleDesignation = "ADMIN";
    }

    public Administrator(String administratorEmail, String administratorPassword) {
        this();
        this.administratorEmail = administratorEmail;
        this.administratorPassword = administratorPassword;
    }

    // Business methods
    public void updateLastLogin() {
        this.lastLoginTimestamp = LocalDateTime.now();
    }

    public boolean isAccountActive() {
        return Boolean.TRUE.equals(this.activeStatus);
    }

    // Getters and Setters
    public Long getAdministratorId() {
        return administratorId;
    }

    public void setAdministratorId(Long administratorId) {
        this.administratorId = administratorId;
    }

    public String getAdministratorName() {
        return administratorName;
    }

    public void setAdministratorName(String administratorName) {
        this.administratorName = administratorName;
    }

    public String getAdministratorEmail() {
        return administratorEmail;
    }

    public void setAdministratorEmail(String administratorEmail) {
        this.administratorEmail = administratorEmail;
    }

    public String getAdministratorPassword() {
        return administratorPassword;
    }

    public void setAdministratorPassword(String administratorPassword) {
        this.administratorPassword = administratorPassword;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRoleDesignation() {
        return roleDesignation;
    }

    public void setRoleDesignation(String roleDesignation) {
        this.roleDesignation = roleDesignation;
    }

    public LocalDateTime getAccountCreationDate() {
        return accountCreationDate;
    }

    public void setAccountCreationDate(LocalDateTime accountCreationDate) {
        this.accountCreationDate = accountCreationDate;
    }

    public LocalDateTime getLastLoginTimestamp() {
        return lastLoginTimestamp;
    }

    public void setLastLoginTimestamp(LocalDateTime lastLoginTimestamp) {
        this.lastLoginTimestamp = lastLoginTimestamp;
    }

    public Boolean getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Boolean activeStatus) {
        this.activeStatus = activeStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Administrator)) return false;
        Administrator that = (Administrator) o;
        return Objects.equals(administratorId, that.administratorId) &&
               Objects.equals(administratorEmail, that.administratorEmail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(administratorId, administratorEmail);
    }

    @Override
    public String toString() {
        return "Administrator{" +
                "administratorId=" + administratorId +
                ", administratorName='" + administratorName + '\'' +
                ", administratorEmail='" + administratorEmail + '\'' +
                ", roleDesignation='" + roleDesignation + '\'' +
                ", activeStatus=" + activeStatus +
                '}';
    }
}
