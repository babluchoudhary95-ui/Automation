package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {
	
	@Test
	public void search() throws Exception {
// hardassertion --> result same time
// soft assertion --> result will store in variable of assertion to get that result we need to called assertall
	
	WebDriver w = new ChromeDriver();
	w.get("https://www.flipkart.com/");
	Thread.sleep(2000);
	
	SoftAssert soft = new SoftAssert();
	w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
	w.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	
	String expecttitle = "Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
	String actualtitle = w.getTitle();
	
	soft.assertEquals(actualtitle,expecttitle);
    // Assert.assertEquals(actualtitle,expecttitle );	
	String expectedElement ="Filters";
	String actualElement =w.findElement(By.cssSelector("div[class=\"UHMz4K\"]")).getText();
	
	
	soft.assertEquals(actualElement,expectedElement );
  //   Assert.assertEquals(actualElement, expectedElement);
	Thread.sleep(2000);
	w.quit();
	soft.assertAll();
	}


}
