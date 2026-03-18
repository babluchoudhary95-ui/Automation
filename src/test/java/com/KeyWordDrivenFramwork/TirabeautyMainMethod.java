package com.KeyWordDrivenFramwork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TirabeautyMainMethod {

	public static void main(String[] args) throws Exception {
    FileInputStream fis = new FileInputStream("./src/test/resources/Tira beautytestcase.xlsx");
    XSSFWorkbook work =new XSSFWorkbook(fis);
    XSSFSheet sheet = work.getSheet("Sheet1");
    for (int i=1; i<=4; i++) {
	XSSFRow row = sheet.getRow(i);
	XSSFCell testSteps = row.getCell(2);
	String[] mteststeps= testSteps.toString().split("[0-9]");
	WebDriver w= null;
	RepoofTirabeauty repo = null;
	for(String teststeps : mteststeps) {
		if (teststeps.trim().equalsIgnoreCase("Launch an chrome browser")) {
			w= new ChromeDriver();
			repo =new  RepoofTirabeauty(w);
		}else if (teststeps.trim().equalsIgnoreCase("navigate to tira beauty")) {
			Thread.sleep(2000);
			w.navigate().to("https://www.tirabeauty.com/");
		}else if (teststeps.trim().equalsIgnoreCase("Enter product name in search textbox")) {
			Thread.sleep(2000);

			repo.searchTextbox("hair oil");
		
		}else if (teststeps.trim().equalsIgnoreCase("submit search data")) {
			Thread.sleep(2000);

			repo.submitSearchData();
		
		}else if (teststeps.trim().equalsIgnoreCase("Click on men categorie")) {
			Thread.sleep(2000);

			repo.clickOnMen();
		}else if (teststeps.trim().equalsIgnoreCase("hover on men categories")) {
			Thread.sleep(2000);

			repo.hoverOnMen();
		}else if (teststeps.trim().equalsIgnoreCase("click on hair oil")) {
			Thread.sleep(2000);

			repo.clickOnHairOil();
		}else if (teststeps.trim().equalsIgnoreCase("click on cart icon")) {
			Thread.sleep(2000);

			repo.cartIcon();
		}else if (teststeps.trim().equalsIgnoreCase("close the chrome browser")) {
			Thread.sleep(2000);

			w.quit();
		}
		
    
	}
    }
	}

}