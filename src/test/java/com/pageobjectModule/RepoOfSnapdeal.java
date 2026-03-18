package com.pageobjectModule;
// 1 . without pagefactory
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class RepoOfSnapdeal {
// repo --> webelement store
	
	private WebDriver w;
// constructor --> variable initializ for webdriver came from executor.
	public RepoOfSnapdeal(WebDriver w) {
// var = value
		this.w =w;		
	}
// locator -->to make locator more user frindely and maintainable.
	private	By searchTextbox = By.id("search-box-input");
private	By product = By.cssSelector("a[class=\"dp-widget-link noUdLine hashAdded\"]");
private	By addTocart = By.id("add-cart-button-id");
// task --> what to be tested / set of action to perform for application validation
public void search() {
	w.findElement(searchTextbox).sendKeys("tshirt");
	}
public void searchAndEnter() {
	w.findElement(searchTextbox).sendKeys("tshirt",Keys.ENTER);
	}
public void firstProduct() {
	w.findElement(product).click();
}
public void addTocart() {
	w.findElement(addTocart).click();
}
}
