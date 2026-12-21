package com.CoffeeCart.Coffee;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Title: " + title);
        Assert.assertTrue(title.contains("Coffee"));
    }

    @Test(priority = 2)
    public void verifyURL() {
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("coffee-cart.app"));
    }

    @Test(priority = 3)
    public void verifyMenuDisplayed() {
        
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Espresso']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Cappuccino']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Mocha']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Flat_White']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Americano']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Cafe_Latte']")).isDisplayed());
        System.out.println("Menu displayed successfully");
    }

    @Test(priority = 4)
    public void verifyEspressoPrice() {
        String pageText = driver.findElement(By.tagName("body")).getText();
        System.out.println("Price check: " + pageText.contains("$10.00"));
        Assert.assertTrue(pageText.contains("$10.00"));
    }
}