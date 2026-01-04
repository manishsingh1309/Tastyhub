package com.culinaryapp.platform.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

/**
 * Global exception handler for the culinary management application.
 * Provides centralized exception handling across all controllers.
 * 
 * @author Manish Singh Chouhan
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle illegal argument exceptions.
     * @param ex the exception
     * @param model the model to add attributes to
     * @return the error view name
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(
        IllegalArgumentException ex, 
        Model model
    ) {
        model.addAttribute("errorTitle", "Invalid Request");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorDetails", 
            "The requested operation could not be completed due to invalid input.");
        return "error_page";
    }

    /**
     * Handle general exceptions.
     * @param ex the exception
     * @param model the model to add attributes to
     * @return the error view name
     */
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex, Model model) {
        model.addAttribute("errorTitle", "System Error");
        model.addAttribute("errorMessage", "An unexpected error occurred");
        model.addAttribute("errorDetails", ex.getMessage());
        return "error_page";
    }

    /**
     * Handle null pointer exceptions.
     * @param ex the exception
     * @return ModelAndView with error information
     */
    @ExceptionHandler(NullPointerException.class)
    public ModelAndView handleNullPointerException(NullPointerException ex) {
        ModelAndView modelAndView = new ModelAndView("error_page");
        modelAndView.addObject("errorTitle", "Data Not Found");
        modelAndView.addObject("errorMessage", 
            "The requested resource could not be found");
        modelAndView.addObject("errorDetails", 
            "Please verify the information and try again");
        return modelAndView;
    }
}
