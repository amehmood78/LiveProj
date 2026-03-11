package com.demoqa.base;

import com.demoqa.utils.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
public class BaseTest {


/**
 * Base Test class - All test classes extend this
 * Handles driver setup and teardown
 */
public class BaseTest {
    
    protected WebDriver driver;
    
    @BeforeEach
    public void setUp() {
        System.out.println("=== Setting up test ===");
        DriverManager.initializeDriver();
        driver = DriverManager.getDriver();
    }
    
    @AfterEach
    public void tearDown() {
        System.out.println("=== Tearing down test ===");
        DriverManager.quitDriver();
    }
}
}
