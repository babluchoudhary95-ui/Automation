package com.testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestingFeatureDemo {       //jisko run nhi krna h us case m enabled ka use krenge
	@Test(priority = 2,invocationCount = 5,enabled = false)//test condition run
	public void chrome() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.google.com/");
	}
	@Test (priority = 1,invocationCount = 2) // invocationcount ->website ko  jitna bar run krna h us case m use krenge
	public void facebook() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.facebook.com/");
	}

}
