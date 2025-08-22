package com.browserstack.test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URL;
import java.util.HashMap;

public class FirstTest {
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
    public void simpleTest() throws InterruptedException {
        // Click on the Login button
        WebElement loginButton = driver.findElement(AppiumBy.accessibilityId("home-button-login"));
        loginButton.click();

        // Enter the username and password details
        WebElement usernameField = driver.findElement(AppiumBy.accessibilityId("login-username-input"));
        WebElement passwordField = driver.findElement(AppiumBy.accessibilityId("login-password-input"));
        WebElement loginSubmitButton = driver.findElement(AppiumBy.accessibilityId("login-submit-button"));

        usernameField.sendKeys("admin");
        passwordField.sendKeys("admin123");
        loginSubmitButton.click();

        Thread.sleep(5000);

        // Verify that the user is logged in
        WebElement logoutButton = driver.findElement(AppiumBy.accessibilityId("Logout"));
        Assert.assertTrue(logoutButton.isDisplayed());
    }
}
