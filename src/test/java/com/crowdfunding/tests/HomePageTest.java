package com.crowdfunding.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageAndLoginUI() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(
                title.toLowerCase().contains("crowd-funding"),
                "Incorrect page title"
        );

        String url = driver.getCurrentUrl();
        Assert.assertTrue(
                url.contains("crowd-funding-app-demo.vercel.app"),
                "Incorrect website URL"
        );
        System.out.println("URL verified: " + url);

        boolean emailDisplayed = driver.findElement(
                By.id("mailid")
        ).isDisplayed();
        Assert.assertTrue(
                emailDisplayed,
                "Login email field is not displayed"
        );
        System.out.println("Login email field verified");

        boolean adminBtnDisplayed = driver.findElement(
                By.id("nav-admin-login-btn")
        ).isDisplayed();
        Assert.assertTrue(
                adminBtnDisplayed,
                "Admin Login button is not displayed"
        );
        System.out.println("Admin Login button verified");
    }
}
