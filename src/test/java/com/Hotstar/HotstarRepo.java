package com.Hotstar;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HotstarRepo {
	WebDriver w;
	public HotstarRepo(WebDriver w) {
		PageFactory.initElements(w, this);
	}
	@FindBy(css="i[class=\"icon-search-line soul-icon NAV_ICON_FONT_SIZE\"]")
	WebElement searchicon;
	
	@FindBy(id="searchBar")
	WebElement searchtextbox;
    @FindBy(css ="i[class=\"icon-close soul-icon text-white ICON_FONTSIZE_05\"]")
	WebElement crossbutton;
	public void searchicon() {
		searchicon.click();
	}
	public void searchtextbox(String search) {
		searchtextbox.sendKeys(search);
	}
	public void crossbutton() {
		crossbutton.click();
	}
}
