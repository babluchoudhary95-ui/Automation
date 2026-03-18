package com.KeyWordDrivenFramwork;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RepoofTirabeauty {
	private WebDriver w;
	public  RepoofTirabeauty(WebDriver w) {
		this.w  =w;
		
	}
	// locator
	By searchTextbox  = By.id("search");
	By men= By.linkText("Men");
	By hairOil = By.linkText("Hair Oil");
	By cartIcon =By.cssSelector("a[class=\"wishlistIcon--biOBu\"]");
// task to be perform
	
	public void searchTextbox(String Search) {
		w.findElement(searchTextbox).sendKeys(Search);
		
	}
	public void clickOnMen() {
		w.findElement(men).click();
	}
	public void hoverOnMen() {
		Actions act = new Actions(w);
		WebElement me = w.findElement(men);
		act.moveToElement(me).perform();
	}
	public void clickOnHairOil() {
		w.findElement(hairOil).click();
	}
	public void cartIcon() {
		w.findElement(cartIcon).click();
	}
	public void submitSearchData() {
		w.findElement(searchTextbox).sendKeys(Keys.ENTER);
	}
	


}
