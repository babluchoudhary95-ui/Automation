package com.pageobjectModule;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Snapdeal {

	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		RepoOfSnapdeal repo = new RepoOfSnapdeal(w);
		
		w.get("https://www.snapdeal.com/");
		Thread.sleep(2000);
		repo.searchAndEnter();
		Thread.sleep(2000);
		repo.firstProduct();
		Thread.sleep(2000);
		String main = w.getWindowHandle();
		Set<String> childAndmain = w.getWindowHandles();
		for (String cm : childAndmain) {
			if (!cm.equals(main)) {
				w.switchTo().window(cm);
				
			}
		}
		repo.addTocart();
		Thread.sleep(5000);
		w.quit();


	}

}
