package com.DataDrivenFramwork;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TiraBeautyProductD {

	public static void main(String[] args) throws Exception {
		
		
		FileInputStream fl = new FileInputStream("/home/lab-01-05/Downloads/teraPData.xlsx");
		
		XSSFWorkbook wrk = new XSSFWorkbook(fl);
		XSSFSheet sht = wrk.getSheet("Sheet1");
		
		for(int i =0; i <=3; i++) {
			XSSFRow row = sht.getRow(i);
			XSSFCell search = row.getCell(0);
			
			
			WebDriver w = new ChromeDriver();
			Thread.sleep(2000);
			w.get("https://www.tirabeauty.com/");
			Thread.sleep(2000);
			w.findElement(By.id("search")).sendKeys(search.toString(),Keys.ENTER);
			Thread.sleep(2000);

			w.quit();
		}
		
	}

}
