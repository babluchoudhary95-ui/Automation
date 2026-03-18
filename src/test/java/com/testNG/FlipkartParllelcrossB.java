package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FlipkartParllelcrossB {
	ThreadLocal<WebDriver> w;
	@Parameters("bro")
	@BeforeMethod
	public void launchAndNavigateFlipkartSite(String browser) throws Exception {
		w=new ThreadLocal<>();
		if (browser.equalsIgnoreCase("chrome")) {
			w.set(new ChromeDriver());
	}else if (browser.equalsIgnoreCase("firefox")) {
		w.set(new FirefoxDriver());
	}
		w.get().get("https://www.flipkart.com");
		Thread.sleep(3000);
		try {
			w.get().findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
		} catch (Exception e) {
	 }
		
	}
	@Test
	public void cart() {
		w.get().findElement(By.cssSelector("a[title=\"Cart\"]")).click();
	}
	@Test
	public void searchtextbox() {
		w.get().findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("moblie");
	}
	@AfterMethod
	public void closeBrowser() {
		w.get().quit();
	}
	


	

}
