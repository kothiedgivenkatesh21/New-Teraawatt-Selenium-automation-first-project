package Testcses;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Apputils.utils;
import library.login_Page;
import library.product_management_refund_serch;

public class product_management_refund_serch_TestCase extends utils {

	
	@Test
	public void refund_serch() {
		
		
		
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		product_management_refund_serch.productmange();
		product_management_refund_serch.productmange_refund();
		
		driver.findElement(By.xpath("//input[@placeholder='Search here']")).sendKeys("hello");
		
		lp.logout();
		
	}
}
