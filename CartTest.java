package com.CoffeeCart.Coffee;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(priority = 1)
    public void addOneCoffeeAndVerifyTotal() {
        driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
        String total = driver.findElement(By.cssSelector("[data-test='checkout']")).getText();
        System.out.println(total);
        Assert.assertTrue(total.contains("Total: $10.00"));
    }

    @Test(priority = 2)
    public void addSameCoffeeTwiceQuantityIncrease() {
        driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
        driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
        String total = driver.findElement(By.cssSelector("[data-test='checkout']")).getText();
        Assert.assertTrue(total.contains("Total: $20.00"));
    }
    @Test
    public void openCartAndVerifyItem() {
        driver.findElement(By.cssSelector("[data-test='Cappuccino']")).click();
        driver.findElement(By.cssSelector("[data-test='checkout']")).click();
        
        String pageText = driver.findElement(By.tagName("body")).getText();
        Assert.assertTrue(pageText.contains("Cappuccino"));
    }

    }