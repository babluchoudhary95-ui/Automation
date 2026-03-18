package com.Grid;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Flipkart {
	RemoteWebDriver w;
    @Parameters("browser")
	@BeforeMethod
	public void launchAnBrowser(String bro) throws Exception {
    	DesiredCapabilities dc = new DesiredCapabilities();
    	dc.setPlatform(Platform.LINUX);
    	dc.setBrowserName(bro);
    	w=new RemoteWebDriver(dc);
    	Thread.sleep(2000);
    	w.get("https://www.flipkart.com/");
    }
    @Test
    public void search() throws Exception {
    	Thread.sleep(2000);
    	w.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
    }
    
	@AfterMethod
    public void tearDown() throws Exception {
    	Thread.sleep(2000);
        w.quit();
    }
	
}
