package com.demoqa.pages;
 import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class LoginPage {

   

/**
 * Page Object for SauceDemo Login Page
 * URL: https://www.saucedemo.com/
 */
public class LoginPage {
    
    // 1. DECLARE WebDriver
    private WebDriver driver;
    private WebDriverWait wait;
    
    // 2. DEFINE Locators (All elements on the page)
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");
    
    // 3. CONSTRUCTOR (Initialize driver)
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // 4. PAGE ACTIONS (Methods to interact with page)
    
    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }
    
    /**
     * Enter username
     */
    public void enterUsername(String username) {
        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(usernameInput)
        );
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    
    /**
     * Enter password
     */
    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(passwordInput);
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
    
    /**
     * Complete login (combines all steps)
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Get error message text
     */
    public String getErrorMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText();
    }
    
    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
}
