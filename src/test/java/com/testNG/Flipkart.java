package com.testNG;



import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Flipkart {
	WebDriver w;
	@Parameters("bro")
	@BeforeMethod
	public void launchAndNavigateFlipkartSite(String browser) throws Exception {
		if (browser.equalsIgnoreCase("chrome")) {
			w=new ChromeDriver();
	}else if (browser.equalsIgnoreCase("firefox")) {
		w=new FirefoxDriver();
	}
		w.get("https://www.flipkart.com");
		Thread.sleep(2000);
		try {
			w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
		} catch (Exception e) {
	 }
		
	}
	@Test
	public void cart() {
		w.findElement(By.cssSelector("a[title=\"Cart\"]")).click();
	}
	@Test
	public void searchtextbox() {
		w.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("moblie");
	}
	@AfterMethod
	public void closeBrowser() {
		w.quit();
	}
	

}
