package com.CoffeeCart.Coffee;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
	@Test
	public void checkoutFlow() throws InterruptedException {
	    driver.findElement(By.cssSelector("[data-test='Espresso']")).click();
	    driver.findElement(By.cssSelector("[data-test='checkout']")).click();
	    Thread.sleep(1000);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    java.util.List<org.openqa.selenium.WebElement> allButtons = driver.findElements(By.tagName("button"));
	    for (org.openqa.selenium.WebElement b : allButtons) {
	        System.out.println("BUTTON FOUND: [" + b.getText() + "] class=" + b.getAttribute("class") + " displayed=" + b.isDisplayed());
	    }
	    Thread.sleep(1000);
	    ((org.openqa.selenium.JavascriptExecutor)driver).executeScript("document.querySelectorAll('button').forEach(b=>{if(b.textContent.trim()==='Checkout') b.click()})");
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("name"))).sendKeys("Test User");
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("email"))).sendKeys("test@test.com");
	    driver.findElement(By.id("submit-payment")).click();
	    Thread.sleep(2000);

	    String pageText = driver.findElement(By.tagName("body")).getText();
	    System.out.println("PAGE TEXT: " + pageText);
	    Assert.assertTrue(pageText.contains("Thanks"));
	}
   
}