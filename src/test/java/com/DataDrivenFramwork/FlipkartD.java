package com.DataDrivenFramwork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestCase;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartD {

	public static void main(String[] args) throws Exception {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/FlipkartSearchData.xlsx");
		
		XSSFWorkbook  work = new XSSFWorkbook(fis);
		
		XSSFSheet sheet =  work.getSheet("Sheet1");
		XSSFRow Row = sheet.getRow(1);
		XSSFCell testDatas = Row.getCell(1);
		String[] testData = testDatas.toString().split(",");
		
		for(String td : testData) {
			WebDriver w = new ChromeDriver();
			Thread.sleep(2000);

			w.get("https://www.Flipkart.com/");
			Thread.sleep(2000);
			w.findElement(By.name("q")).sendKeys(td,Keys.ENTER);
			Thread.sleep(2000);

			w.quit();
		}
}

}
