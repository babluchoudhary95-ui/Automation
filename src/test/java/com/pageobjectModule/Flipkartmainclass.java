package com.pageobjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkartmainclass {

	public static void main(String[] args) throws Exception {
		WebDriver w =new ChromeDriver();
		w.get("https://www.flipkart.com/");
		w.manage().window().maximize();
		FlipkartPageRepo fb = new FlipkartPageRepo(w);
		Thread.sleep(5000);
		fb.searchtextbox();
		Thread.sleep(2000);

		fb.clickcart();

	}

}
