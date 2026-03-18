package com.testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlipkartDataprovider {
WebDriver w;
@BeforeMethod
public void launchAnBrowser() throws Exception {
	w= new ChromeDriver();
	w.get("https://www.flipkart.com/");
	Thread.sleep(2000);
	try {
		Thread.sleep(2000);

		w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
	} catch (Exception e) {
 }

}
@Test(dataProviderClass = TestData.class,dataProvider = "SearchWithTitle")
public void search(String search,String expectedTitle) throws Exception {
	Thread.sleep(2000);

	w.findElement(By.name("q")).sendKeys(search,Keys.ENTER);
	Thread.sleep(2000);
	Assert.assertEquals(w.getTitle(), expectedTitle);
}
@AfterMethod
public void closeAnBrowser() {
	w.quit();
}


}
