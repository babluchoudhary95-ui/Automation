package com.StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Flipkart {
	WebDriver w;
	@Given("launch an chrome browser")
	public void launch_an_chrome_browser() {
	 w= new ChromeDriver();  
	}
	@Given("Navigate to flipkart site")
	public void navigate_to_flipkart_site() {
		w.get("https://www.flipkart.com/");
	}
	@Given("click on cross icon of login option")
	public void click_on_cross_icon_of_login_option() throws Exception {
		Thread.sleep(2000);

	   w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();	
	 }
	@When("user provide {string} in search textbox")
	public void user_provide_in_search_textbox(String Search) throws Exception {
		Thread.sleep(2000);
     w.findElement(By.name("q")).sendKeys(Search); 
	}
	@When("user submit the data by click on search icon")
	public void user_submit_the_data_by_click_on_search_icon() throws Exception {
		Thread.sleep(2000);
		w.findElement(By.className("XFwMiH")).click();
	}
	@Then("validate user search product sucessfully by pageTitle is {string}")
	public void validate_user_search_product_sucessfully_by_page_title_is(String expectedTitle) {
	    Assert.assertEquals(w.getTitle(), expectedTitle);
	}
	@Then("close chrome browser")
	public void close_chrome_browser() {
	    w.quit();
	}

}
