package com.demoqa.base.tests;
import com.demoqa.base.BaseTest;
    import com.demoqa.pages.LoginPage;
    import com.demoqa.pages.ProductsPage;
    import org.junit.jupiter.api.DisplayName;
    import org.junit.jupiter.api.Test;
    
    import static org.junit.jupiter.api.Assertions.*;
    import static org.junit.Assert.assertEquals;
    import static org.junit.Assert.assertTrue;

public class LoginTest {

    
    
    /**
     * Test cases for Login functionality
     */
    public class LoginTest extends BaseTest {
        
        @Test
        @DisplayName("Successful login with valid credentials")
        public void testSuccessfulLogin() {
            // Step 1: Create page object
            LoginPage loginPage = new LoginPage(driver);
            
            // Step 2: Navigate to login page
            loginPage.navigateToLoginPage();
            
            // Step 3: Perform login
            loginPage.login("standard_user", "secret_sauce");
            
            // Step 4: Create products page object
            ProductsPage productsPage = new ProductsPage(driver);
            
            // Step 5: Verify successful login
            assertTrue(productsPage.isOnProductsPage(), 
                "User should be on products page after successful login");
            assertEquals("Products", productsPage.getPageTitle(), 
                "Page title should be 'Products'");
        }
        
        @Test
        @DisplayName("Login fails with invalid username")
        public void testLoginWithInvalidUsername() {
            // Arrange
            LoginPage loginPage = new LoginPage(driver);
            
            // Act
            loginPage.navigateToLoginPage();
            loginPage.login("invalid_user", "secret_sauce");
            
            // Assert
            assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed");
            String errorMsg = loginPage.getErrorMessage();
            assertTrue(errorMsg.contains("Username and password do not match"), 
                "Error message should indicate invalid credentials");
        }
        
        @Test
        @DisplayName("Login fails with invalid password")
        public void testLoginWithInvalidPassword() {
            LoginPage loginPage = new LoginPage(driver);
            
            loginPage.navigateToLoginPage();
            loginPage.login("standard_user", "wrong_password");
            
            assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for wrong password");
        }
        
        @Test
        @DisplayName("Login fails with empty credentials")
        public void testLoginWithEmptyCredentials() {
            LoginPage loginPage = new LoginPage(driver);
            
            loginPage.navigateToLoginPage();
            loginPage.clickLoginButton();
            
            assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for empty credentials");
            String errorMsg = loginPage.getErrorMessage();
            assertTrue(errorMsg.contains("Username is required"), 
                "Error should indicate username is required");
        }
        
        @Test
        @DisplayName("Locked user cannot login")
        public void testLockedUserLogin() {
            LoginPage loginPage = new LoginPage(driver);
            
            loginPage.navigateToLoginPage();
            loginPage.login("locked_out_user", "secret_sauce");
            
            assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for locked user");
            String errorMsg = loginPage.getErrorMessage();
            assertTrue(errorMsg.contains("locked out"), 
                "Error should indicate user is locked");
        }
    }
}


