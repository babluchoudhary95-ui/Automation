package com.testNG;

import org.testng.annotations.DataProvider;

public class TestDataTirabeauty {
	
		@DataProvider(name="TestDataTirabeauty")
		public String[][] search() {
		
			String[][] arr= new String[4][2];
			arr[0][0]="shampoo";
			arr[0][1]="https://www.tirabeauty.com/products/?q=shampoo";
			
			arr[1][0]="hairoil";
			arr[1][1]="https://www.tirabeauty.com/products/?q=hairoil";
			
			arr[2][0]="makeupkit";
			arr[2][1]="https://www.tirabeauty.com/products/?q=makeupkit";
			
			arr[3][0]="bodyoil";
			arr[3][1]="https://www.tirabeauty.com/products/?q=bodyoil";
			return arr;
		}

	
}