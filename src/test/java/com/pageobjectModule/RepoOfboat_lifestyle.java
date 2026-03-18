package com.pageobjectModule;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class RepoOfboat_lifestyle {
	WebDriver w;
	public RepoOfboat_lifestyle(WebDriver w) {
		PageFactory.initElements(w, this);
		this.w=w;
	}
	// Attribute webelement and locator
	@FindBy(css= "label[class=\"predictive-search__input__lable predictive-search__input_desk_lable\"]")
	WebElement searchTextbox;
	@FindBy(css = "div[class=\"search-clear-icon\"]")
	WebElement clearSearchTextbox;
	@FindBy(xpath ="//*[@class=\"st-inner-box\"]/div[1]/a" )
	WebElement product;
	@FindBy(css = "iframe[title=\"Order Form_Shopify\"]")
	WebElement countmeframe;
	@FindBy(css="button[aria-label=\"Count me in!\"]")
	WebElement countme;
//Action
	public void searchText() {
		Actions act = new Actions(w);
		act.moveToElement(searchTextbox).click().sendKeys("nirvana").perform();
	}
	public void product() {
		product.click();
	}
	public void SwitchToCountmeIframe() {
		WebDriverWait wt= new WebDriverWait(w, Duration.ofSeconds(30));
		wt.until(ExpectedConditions.visibilityOf(countmeframe));
		w.switchTo().frame(countmeframe);
		countme.click();
		w.switchTo().parentFrame();
	}
	

}
