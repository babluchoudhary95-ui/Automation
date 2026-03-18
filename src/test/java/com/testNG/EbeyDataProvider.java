package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EbeyDataProvider {
	WebDriver w;
	@BeforeMethod
	public void  launchAnBrowser() {
		w = new ChromeDriver();
		w.get("https://www.ebay.com/");
		
	
	}
	@Test(dataProviderClass = TestData.class,dataProvider = "ebay")
	public void search(String search) {
		w.findElement(By.id("gh-ac")).sendKeys(search,Keys.ENTER);
	}
	@AfterMethod
	public void closeAnBrowser() {
		w.quit();
	}
}
