package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class AdminApprovalTest extends BaseTest {

    @Test
    public void verifyAdminCampaignApprovalModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        driver.get("https://crowd-funding-app-demo.vercel.app/admin-login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("admin-portal-userid"))).sendKeys("ADMIN");
        driver.findElement(By.id("admin-portal-passcode")).sendKeys("ADMIN");
        driver.findElement(By.id("admin-submit-btn")).click();

        wait.until(ExpectedConditions.urlContains("/admin"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".admin-title")));
        System.out.println("Admin logged into Admin Dashboard");

        driver.findElement(By.xpath("//button[contains(.,'Pending Approvals')]")).click();
        System.out.println("Opened Pending Approvals tab");

        List<WebElement> approveButtons = driver.findElements(By.cssSelector(".btn-approve-primary"));
        System.out.println("Pending campaigns found: " + approveButtons.size());
        Assert.assertTrue(approveButtons.size() > 0, "No pending campaigns available to approve");

        approveButtons.get(0).click();
        WebElement toast = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".admin-notification-toast"))
        );
        Assert.assertTrue(
                toast.getText().contains("approved"),
                "Expected campaign approval toast notification"
        );
        System.out.println("Campaign approval confirmed: " + toast.getText());
    }
}
