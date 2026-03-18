package com.hybridDrivenFramework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.KeyWordDrivenFramwork.RepoofTirabeauty;

public class Tirabeauty { 
    
	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("./src/test/resources/Tira beautytestcase.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		Logger log = LogManager.getFormatterLogger();
		for(int i = 1; i<= 4; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell Testdatas =row.getCell(3);
			DataFormatter dt = new DataFormatter();
			String[] testdata = dt.formatCellValue(Testdatas).split(",");
			for(String td : testdata) {
				XSSFCell TestSteps = row.getCell(2);
				String[] testStep = TestSteps.toString().split("[0-9]");
				WebDriver w = null;
				RepoofTirabeauty repo = null;
				for(String ts : testStep) {
					if (ts.trim().equalsIgnoreCase("Launch an chrome browser")) {
						w = new ChromeDriver();
				        log.info("launch an chrome browser");

						repo = new RepoofTirabeauty(w);
					}else if (ts.trim().equalsIgnoreCase("navigate to tira beauty")) {
						Thread.sleep(2000);
						w.navigate().to("https://www.tirabeauty.com/");
				        log.info("navigate to tirabeauty  site");

					}else if (ts.trim().equalsIgnoreCase("Enter product name in search textbox")) {
						
						Thread.sleep(2000);

						repo.searchTextbox(td);
						log.info("Enter product name in search textbox");
					
					}else if (ts.trim().equalsIgnoreCase("submit search data")) {
						Thread.sleep(2000);

						repo.submitSearchData();
					    log.info("submit search data");
					}else if (ts.trim().equalsIgnoreCase("Click on men categorie")) {
						Thread.sleep(2000);

						repo.clickOnMen();
						log.info("Click on men categorie");
					}else if (ts.trim().equalsIgnoreCase("hover on men categories")) {
						Thread.sleep(2000);

						repo.hoverOnMen();
						log.info("hover on men categories");
					}else if (ts.trim().equalsIgnoreCase("click on hair oil")) {
						Thread.sleep(2000);

						repo.clickOnHairOil();
						log.info("click on hair oil");
					}else if (ts.trim().equalsIgnoreCase("click on cart icon")) {
						Thread.sleep(2000);

						repo.cartIcon();
						log.info("click on cart icon");
					}else if (ts.trim().equalsIgnoreCase("close the chrome browser")) {
						Thread.sleep(2000);
                        w.quit();
                    	log.info("close chrome browser");

					}
					
				}
			}
		}
	
		
	}

}
