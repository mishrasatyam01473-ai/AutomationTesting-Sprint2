package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class DashboardTest extends BaseTest {

    @Test
    public void verifyUserDashboardModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        System.out.println("Navigated to User Dashboard");

        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".dashboard-header h1")));
        Assert.assertEquals(heading.getText().trim(), "My Dashboard");
        System.out.println("Dashboard heading verified: " + heading.getText().trim());
    }
}
