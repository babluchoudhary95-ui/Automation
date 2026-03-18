package com.testNG;

import org.testng.annotations.DataProvider;

import net.bytebuddy.asm.Advice.Return;

public class TestData {
	@DataProvider(name="Flipkart search")
	public String[] search() {
		String[] arr = {"Mobile","LAPTOP","Charger","Ac","ram","mouse","Keybord","graphic card","Ryzen"};
			
		return arr;
	}
//	@DataProvider(name ="ebay")
//	public String[] search1() {
//		String[] arr = {"Mobile","LAPTOP","Charger","Ac","ram","mouse","Keybord","graphic card","Ryzen"};
//		return arr;
//	}
//2D	
	@DataProvider (name = "SearchWithTitle")
	public String[][] searchs(){
		
		String[][]arr = new String[4][2];
		arr[0][0]= "mobile";
		arr[0][1]="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		arr[1][0]="laptop";
		arr[1][1]="Laptop- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		arr[2][0]="Nvme";
		arr[2][1]="Nvme- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		arr[3][0]="ram";
		arr[3][1]="Ram- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		return arr;
	}
    
}
