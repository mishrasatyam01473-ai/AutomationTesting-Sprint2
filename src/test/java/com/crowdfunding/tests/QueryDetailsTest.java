package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class QueryDetailsTest extends BaseTest {

    @Test
    public void verifyQueryFormModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        driver.get("https://crowd-funding-app-demo.vercel.app/query-form");
        Assert.assertTrue(driver.findElement(By.id("query-name")).isDisplayed(), "Query form not displayed");
        System.out.println("Query form displayed");

        WebElement name = driver.findElement(By.cssSelector("input[name='name']"));
        name.sendKeys("Rahul Sharma");
        Assert.assertEquals(name.getAttribute("value"), "Rahul Sharma");
        System.out.println("Supporter name entered and verified");

        WebElement email = driver.findElement(By.cssSelector("input[name='email']"));
        email.sendKeys("rahul@gmail.com");
        Assert.assertEquals(email.getAttribute("value"), "rahul@gmail.com");
        System.out.println("Supporter email entered and verified");

        WebElement phone = driver.findElement(By.cssSelector("input[name='phone']"));
        phone.sendKeys("9876543210");
        Assert.assertEquals(phone.getAttribute("value"), "9876543210");
        System.out.println("Supporter phone entered and verified");

        driver.findElement(By.cssSelector("select[name='subject']")).sendKeys("Campaign Support");
        driver.findElement(By.cssSelector("textarea[name='message']")).sendKeys(
                "I want to enquire about campaign donations."
        );
        System.out.println("Supporter subject and message entered");
    }
}
