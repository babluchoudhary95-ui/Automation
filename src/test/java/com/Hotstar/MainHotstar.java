package com.Hotstar;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.KeyWordDrivenFramwork.RepoofTirabeauty;
public class MainHotstar {
	public static void main(String[] args) throws Exception {
	    FileInputStream fis = new FileInputStream("./src/test/resources/Hotstar.xlsx");
	    XSSFWorkbook work =new XSSFWorkbook(fis);
	    XSSFSheet sheet = work.getSheet("Sheet1");
	    for (int i=1; i<=3; i++) {
	    	XSSFRow row = sheet.getRow(i);
			XSSFCell Testdatas =row.getCell(3);
			DataFormatter dt = new DataFormatter();
			String[] testdata = dt.formatCellValue(Testdatas).split(",");
			for(String td : testdata) {
				XSSFCell TestSteps = row.getCell(2);
				String[] testStep = TestSteps.toString().split("[0-9]");
				WebDriver w = null;
				HotstarRepo repo = null;
				for(String ts : testStep) {
			if (ts.trim().equalsIgnoreCase("Launch an chrome browser")) {
				w= new ChromeDriver();
				repo =new HotstarRepo(w);
			}else if (ts.trim().equalsIgnoreCase("navigate to hotstar")) {
				Thread.sleep(2000);
				w.navigate().to("https://www.hotstar.com/");
			}else if (ts.trim().equalsIgnoreCase("click on search icon")) {
				Thread.sleep(2000);
                 repo.searchicon();
			}else if (ts.trim().equalsIgnoreCase("enter movie name")) {
				Thread.sleep(2000);
                 repo.searchtextbox(td);
			}else if (ts.trim().equalsIgnoreCase("click the cross button")) {
				Thread.sleep(2000);
                 repo.crossbutton();
			}else if (ts.trim().equalsIgnoreCase("close the chrome browser")) {
				Thread.sleep(2000);
                w.quit();
			}
			  }
			}
	    }
		}
     }
