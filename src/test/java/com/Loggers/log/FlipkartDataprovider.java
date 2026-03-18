package com.Loggers.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testNG.TestData;

public class FlipkartDataprovider {
WebDriver w;
Logger log;
@BeforeMethod
public void launchAnBrowser() throws Exception {
	log= LogManager.getFormatterLogger();
	try {
		w= new ChromeDriver();
        log.info("launch an chrome browser");
	} catch (Exception e) {
		log.error("chrome browser has not been launch");
	}try {
		w.get("https://www.flipkart.com/");
        log.info("navigate to flipkart site");
	} catch (Exception e) {
		log.error(e+" navigation failed to flipkart site");
	}
	Thread.sleep(2000);
	try {
		Thread.sleep(2000);

		w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
		log.info("login option has been closed");
	} catch (Exception e) {
		log.warn("either login option is not display or element locating failed");
 }

}
@Test(dataProviderClass = TestData.class,dataProvider = "SearchWithTitle")
public void search(String search,String expectedTitle) throws Exception {
	Thread.sleep(2000);

	w.findElement(By.name("q")).sendKeys(search,Keys.ENTER);
	log.info("user Enter" +search+" in search text box and click on enter button in keyboard");

	Thread.sleep(2000);
	Assert.assertEquals(w.getTitle(), expectedTitle);
}
@AfterMethod
public void closeAnBrowser() {
	w.quit();
	log.info("close chrome browser");
}


}
