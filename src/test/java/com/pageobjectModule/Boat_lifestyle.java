package com.pageobjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Boat_lifestyle {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		
		RepoOfboat_lifestyle  b = new RepoOfboat_lifestyle(w);
		w.manage().window().maximize();
		w.get("https://www.boat-lifestyle.com/");
		Thread.sleep(2000);

		b.SwitchToCountmeIframe();
	    Thread.sleep(2000);
		
        b.searchText();
		Thread.sleep(2000);
        b.product();
		
	}

}
