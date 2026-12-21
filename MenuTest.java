package com.CoffeeCart.Coffee;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MenuTest extends BaseTest {
    @Test(priority=1)
    public void verifyMenuDisplayed(){
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-test='Espresso']")).isDisplayed());
        System.out.println("Menu displayed");
    }

    @Test(priority=2)
    public void addEspressoToCart(){
        driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
        String total = driver.findElement(By.cssSelector("[data-test='checkout']")).getText();
        System.out.println(total);
        Assert.assertTrue(total.contains("Total: $10.00"));
    }

    @Test(priority=3)
    public void addMultipleCoffees(){
        driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
        driver.findElement(By.cssSelector("[data-test='Cappuccino']")).click();
        driver.findElement(By.cssSelector("[data-test='Mocha']")).click();
        String total = driver.findElement(By.cssSelector("[data-test='checkout']")).getText();
        Assert.assertTrue(total.contains("Total:"));
    }
}