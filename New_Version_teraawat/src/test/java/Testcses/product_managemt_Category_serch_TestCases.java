package Testcses;

import org.testng.annotations.Test;

import Apputils.FakerUtils;
import Apputils.utils;
import library.login_Page;
import library.product_managemt_Category_serch;

public class product_managemt_Category_serch_TestCases extends utils {

	
	@Test
	
	public void Category_sech_btn() throws InterruptedException {
		
		String name = FakerUtils.getFirstName();
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		product_managemt_Category_serch.productmange();
		product_managemt_Category_serch.productmange_Categary();
		
		Thread.sleep(5000);
		
		product_managemt_Category_serch.Category_serch(name);
		
		lp.logout();
	}
}
