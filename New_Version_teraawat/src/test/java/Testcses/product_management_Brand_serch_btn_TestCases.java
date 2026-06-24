package Testcses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v148.debugger.model.SearchMatch;
import org.testng.Assert;
import org.testng.annotations.Test;

import Apputils.utils;
import library.login_Page;
import library.product_management_Brand_serch_btn;

public class product_management_Brand_serch_btn_TestCases extends utils {

	
	@Test
	public void Brand_search_button() throws InterruptedException {
		
		
		//String testData="india";
		
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		
		product_management_Brand_serch_btn.productmange();
		product_management_Brand_serch_btn.productmange_Brand();
		product_management_Brand_serch_btn.serch_data("usa");
		
		//String expected = "usa";

		
		Thread.sleep(5000);
	}
}
