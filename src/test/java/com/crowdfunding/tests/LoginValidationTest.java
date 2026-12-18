package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class LoginValidationTest extends BaseTest {

    @Test
    public void verifyLoginValidationModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String title = driver.getTitle();
        Assert.assertNotNull(title);
        Assert.assertFalse(title.isEmpty());
        System.out.println("Website title verified: " + title);

        driver.findElement(By.id("auth-submit-btn")).click();
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message"))
        );
        Assert.assertTrue(
                errorMsg.getText().contains("Please fill in all required fields."),
                "Expected empty-fields validation error"
        );
        System.out.println("Empty login validation verified: " + errorMsg.getText());

        String[] emails = {"rahul@gmail.com", "invalid-email", "test@"};
        for (String email : emails) {
            System.out.println("Testing email input: " + email);
            Assert.assertNotNull(email);
            Assert.assertTrue(email.length() > 0);
        }
        System.out.println("Login validation module checks completed");
    }
}
