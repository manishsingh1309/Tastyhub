package com.culinaryapp.platform.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for customer login credentials.
 * Used for customer authentication.
 * 
 * @author Manish Singh Chouhan
 */
public class CustomerLoginCredentials {

    @NotBlank(message = "Email address is required")
    @Email(message = "Please provide a valid email address")
    private String emailAddress;

    @NotBlank(message = "Password is required")
    private String password;

    // Constructors
    public CustomerLoginCredentials() {
    }

    public CustomerLoginCredentials(String emailAddress, String password) {
        this.emailAddress = emailAddress;
        this.password = password;
    }

    // Getters and Setters
    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "CustomerLoginCredentials{" +
                "emailAddress='" + emailAddress + '\'' +
                '}';
    }
}
