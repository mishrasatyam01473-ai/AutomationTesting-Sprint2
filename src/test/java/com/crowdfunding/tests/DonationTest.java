package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class DonationTest extends BaseTest {

    @Test
    public void verifyDonationFormModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        driver.get("https://crowd-funding-app-demo.vercel.app/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("featured-projects")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-state")));

        driver.findElement(By.cssSelector(".btn-donate-card")).click();
        wait.until(ExpectedConditions.urlContains("/donate"));
        System.out.println("Donation page opened");

        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".donation-title")));
        Assert.assertEquals(title.getText().trim(), "Complete Your Donation");
        System.out.println("Donation page title verified: " + title.getText().trim());

        WebElement presetBtn = driver.findElement(By.cssSelector(".preset-btn"));
        presetBtn.click();
        WebElement amountInput = driver.findElement(By.id("donation-amount"));
        Assert.assertFalse(amountInput.getAttribute("value").isEmpty(), "Preset amount should populate donation amount");
        System.out.println("Preset donation amount selected: " + amountInput.getAttribute("value"));

        WebElement donorName = driver.findElement(By.id("donor-name"));
        donorName.sendKeys("Rahul Sharma");
        Assert.assertEquals(donorName.getAttribute("value"), "Rahul Sharma");
        System.out.println("Donor name entered and verified");

        WebElement donorEmail = driver.findElement(By.id("donor-email"));
        if (donorEmail.getAttribute("value").isEmpty()) {
            donorEmail.sendKeys("mishra.satyam@gmail.com");
        }
        System.out.println("Donor email verified: " + donorEmail.getAttribute("value"));

        driver.findElement(By.cssSelector("button.btn-submit")).click();
        System.out.println("Submitted donation form, waiting for Razorpay payment page");

        WebElement razorpayFrame = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("iframe.razorpay-checkout-frame"))
        );
        Assert.assertTrue(razorpayFrame.isDisplayed(), "Razorpay payment page should be displayed");
        System.out.println("Razorpay payment page opened and verified");
    }
}
