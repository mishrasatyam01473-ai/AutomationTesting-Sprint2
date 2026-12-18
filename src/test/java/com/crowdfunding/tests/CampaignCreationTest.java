package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CampaignCreationTest extends BaseTest {

    @Test
    public void verifyCampaignCreationModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        driver.get("https://crowd-funding-app-demo.vercel.app/create-programme");
        System.out.println("Create Campaign page opened");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='title']")))
                .sendKeys("Clean Water Initiative " + System.currentTimeMillis());
        driver.findElement(By.cssSelector("textarea[name='description']"))
                .sendKeys("Automated QA test campaign for clean drinking water.");
        driver.findElement(By.cssSelector("input[name='goal']")).sendKeys("50000");

        WebElement creatorInput = driver.findElement(By.cssSelector("input[name='creator']"));
        if (creatorInput.getAttribute("value").isEmpty()) {
            creatorInput.sendKeys("QA Creator");
        }
        driver.findElement(By.cssSelector("input[name='image']"))
                .sendKeys("https://example.com/banner.jpg");
        System.out.println("Campaign creation form filled");

        driver.findElement(By.cssSelector("button.create-button")).click();
        WebElement successBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".success-message")));
        Assert.assertTrue(
                successBox.getText().contains("Pending Admin Approval"),
                "Expected Pending Admin Approval confirmation"
        );
        System.out.println("Campaign submitted successfully: Pending Admin Approval");
    }
}
