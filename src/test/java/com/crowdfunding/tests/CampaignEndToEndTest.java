package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CampaignEndToEndTest extends BaseTest {

    @Test
    public void completeCampaignFlow() {
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(25)
        );

        // Step 1: Verify website
        Assert.assertTrue(
                driver.getCurrentUrl().contains("crowd-funding-app-demo")
        );
        System.out.println("Step 1: Crowdfunding website URL verified");

        // Step 2: Sign in and navigate to home campaigns
        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        driver.get("https://crowd-funding-app-demo.vercel.app/");
        System.out.println("Step 2: User signed in and navigated to home page");

        // Step 3: Wait for featured projects section
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("featured-projects")
                )
        );
        System.out.println("Step 3: Featured projects section opened");

        // Step 4: Verify featured projects information
        Assert.assertTrue(
                driver.findElement(By.id("featured-projects"))
                        .isDisplayed()
        );
        System.out.println("Step 4: Featured projects section verified");

        // Step 5: Navigate to Donate page
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-state")));
        WebElement donateBtn = driver.findElement(By.cssSelector(".btn-donate-card"));
        donateBtn.click();
        wait.until(ExpectedConditions.urlContains("/donate"));
        System.out.println("Step 5: Navigated to Donate page - End-to-End flow completed");
    }
}
