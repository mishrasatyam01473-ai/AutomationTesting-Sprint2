package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class CampaignListTest extends BaseTest {

    @Test
    public void verifyCampaignDiscoveryModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.findElement(By.id("mailid")).sendKeys("mishra.satyam@gmail.com");
        driver.findElement(By.id("passcode")).sendKeys("satyam123");
        driver.findElement(By.id("auth-submit-btn")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        System.out.println("Logged in and redirected to dashboard");

        driver.get("https://crowd-funding-app-demo.vercel.app/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("featured-projects")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-state")));

        List<WebElement> campaigns = driver.findElements(
                By.cssSelector(".campaign-card")
        );
        System.out.println("Total campaigns: " + campaigns.size());
        Assert.assertTrue(
                campaigns.size() > 0,
                "No campaign cards displayed"
        );

        List<WebElement> campaignTitles = driver.findElements(
                By.cssSelector(".campaign-card h3")
        );
        for (WebElement campaign : campaignTitles) {
            System.out.println("Campaign Title: " + campaign.getText());
        }
        Assert.assertTrue(
                campaignTitles.size() > 0,
                "Campaign titles not displayed"
        );

        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(.,'Donate')]")
        );
        Assert.assertTrue(
                buttons.size() > 0,
                "Donate button not found"
        );
        System.out.println("Donate button verified");
    }
}
