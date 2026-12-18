package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class AdminLoginTest extends BaseTest {

    @Test
    public void verifyAdminLoginModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.get("https://crowd-funding-app-demo.vercel.app/admin-login");
        System.out.println("Admin login page opened");

        WebElement userId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("admin-portal-userid")));
        WebElement passcode = driver.findElement(By.id("admin-portal-passcode"));

        userId.sendKeys("WRONG_ADMIN");
        passcode.sendKeys("WRONG_PASS");
        driver.findElement(By.id("admin-submit-btn")).click();

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-message")));
        Assert.assertTrue(
                errorMsg.getText().contains("Invalid Admin User ID or Password."),
                "Expected invalid admin credentials error"
        );
        System.out.println("Invalid admin login rejected: " + errorMsg.getText());

        userId.clear();
        userId.sendKeys("ADMIN");
        passcode.clear();
        passcode.sendKeys("ADMIN");
        driver.findElement(By.id("admin-submit-btn")).click();

        wait.until(ExpectedConditions.urlContains("/admin"));
        WebElement adminTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".admin-title")));
        Assert.assertEquals(adminTitle.getText().trim(), "Admin Dashboard");
        System.out.println("Valid admin login succeeded: " + adminTitle.getText().trim());
    }
}
