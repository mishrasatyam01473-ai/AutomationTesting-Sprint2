package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class CampaignImageTest extends BaseTest {

    @Test
    public void verifyCampaignBannerImagesRendered() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        driver.get("https://crowd-funding-app-demo.vercel.app/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("featured-projects")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-state")));
        System.out.println("Checking campaign banner images inside .campaign-card");

        List<WebElement> images = driver.findElements(By.cssSelector(".campaign-card img"));
        System.out.println("Campaign images found: " + images.size());
        Assert.assertTrue(
                images.size() > 0,
                "BUG-003: Campaign cards do not render banner images (expected .campaign-card img)"
        );
    }
}
