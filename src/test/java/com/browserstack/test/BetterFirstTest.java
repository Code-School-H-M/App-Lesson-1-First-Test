package com.browserstack.test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URL;
import java.util.HashMap;

public class BetterFirstTest {
    public AppiumDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        MutableCapabilities capabilities = new MutableCapabilities();
        HashMap<String, String> bstackOptions = new HashMap<>();
        bstackOptions.putIfAbsent("source", "testng-java:sample-sdk:v1.0");
        capabilities.setCapability("bstack:options", bstackOptions);
        driver = new AppiumDriver(new URL("https://hub.browserstack.com/wd/hub"), capabilities);
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void betterSimpleTest() {
        try {
            // Click on the Login button
            driver.findElement(AppiumBy.accessibilityId("home-button-login")).click();

            // Enter the username and password details
            driver.findElement(AppiumBy.accessibilityId("login-username-input")).sendKeys("admin");
            driver.findElement(AppiumBy.accessibilityId("login-password-input")).sendKeys("admin123");
            driver.findElement(AppiumBy.accessibilityId("login-submit-button")).click();

            Thread.sleep(5000);

            // Verify that the user is logged in
            Assert.assertTrue(driver.findElement(AppiumBy.accessibilityId("Logout")).isDisplayed());
        } catch (Exception e) {
            // Log the exception for debugging purposes
            System.err.println("An error occurred during the test: " + e.getMessage());
            Assert.fail("Test failed due to an exception: " + e.getMessage());
        }
    }
}
