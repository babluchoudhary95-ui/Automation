package com.pageobjectModule;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class FlipkartPageRepo {
	WebDriver w;
	
	public FlipkartPageRepo(WebDriver w) {
		this.w = w;
		
	}
    By searchtextbox = By.cssSelector("input[class=\"nw1UBF v1zwn25\"]");
    By cart = By.cssSelector("svg[class=\"v_7pKG\"]");
   
   public void searchtextbox () {
	   w.findElement(searchtextbox).sendKeys("mobile",Keys.ENTER);
	    
   }
   public void clickcart () {
	   w.findElement(cart).click(); 
   }
  
    

}
