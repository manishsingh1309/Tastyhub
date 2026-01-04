package com.culinaryapp.platform.web;

import com.culinaryapp.platform.businesslogic.CulinaryItemManagementService;
import com.culinaryapp.platform.dto.AdministratorLoginCredentials;
import com.culinaryapp.platform.models.CulinaryItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * Main controller handling homepage, product catalog, and general navigation.
 * Provides public-facing pages without authentication requirements.
 * 
 * @author Manish Singh Chouhan
 */
@Controller
@RequestMapping("/")
public class MainNavigationController {

    private final CulinaryItemManagementService culinaryItemService;

    @Autowired
    public MainNavigationController(CulinaryItemManagementService culinaryItemService) {
        this.culinaryItemService = culinaryItemService;
    }

    /**
     * Display the homepage/landing page.
     * @return homepage view name
     */
    @GetMapping(value = {"", "/", "/homepage"})
    public String displayHomepage() {
        return "Home";
    }

    /**
     * Display the product catalog page.
     * @param model the model to add attributes to
     * @return products view name
     */
    @GetMapping("/catalog")
    public String displayProductCatalog(Model model) {
        List<CulinaryItem> availableItems = culinaryItemService.retrieveAvailableItems();
        model.addAttribute("products", availableItems);
        model.addAttribute("pageTitle", "Product Catalog");
        return "Products";
    }

    /**
     * Display all products (alternative route).
     * @param model the model to add attributes to
     * @return products view name
     */
    @GetMapping("/items/browse")
    public String browseAllItems(Model model) {
        List<CulinaryItem> items = culinaryItemService.retrieveAllCulinaryItems();
        model.addAttribute("products", items);
        return "Products";
    }

    /**
     * Display store location information.
     * @return location view name
     */
    @GetMapping("/find-us")
    public String displayLocationInfo() {
        return "Locate_us";
    }

    /**
     * Display about us page.
     * @return about page view name
     */
    @GetMapping("/about-us")
    public String displayAboutPage() {
        return "About";
    }

    /**
     * Display login page.
     * @param model the model to add attributes to
     * @return login view name
     */
    @GetMapping("/authenticate")
    public String displayAuthenticationPage(Model model) {
        model.addAttribute("adminLogin", new AdministratorLoginCredentials());
        model.addAttribute("pageTitle", "Authentication Portal");
        return "Login";
    }

    /**
     * Alternative route for login page.
     * @param model the model to add attributes to
     * @return login view name
     */
    @GetMapping("/signin")
    public String displaySignInPage(Model model) {
        model.addAttribute("adminLogin", new AdministratorLoginCredentials());
        return "Login";
    }

    /**
     * Display registration page for new customers.
     * @return registration view name
     */
    @GetMapping("/register-account")
    public String displayRegistrationPage() {
        return "register";
    }
}
