package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TiraBeautyDataProvider {
	WebDriver w;
	@BeforeMethod
	public void launchAnBrowser() throws Exception {
		w= new ChromeDriver();
		w.get("https://www.tirabeauty.com/");
		

	}
	@Test(dataProviderClass = TestDataTirabeauty.class,dataProvider = "TestDataTirabeauty")
	public void search1(String search,String expectedURL) throws Exception {
		Thread.sleep(2000);

		w.findElement(By.id("search")).sendKeys(search,Keys.ENTER);
		Thread.sleep(2000);
		Assert.assertEquals(w.getCurrentUrl(), expectedURL);
	}
	@AfterMethod
	public void closeAnBrowser() {
		w.quit();
	}


}
