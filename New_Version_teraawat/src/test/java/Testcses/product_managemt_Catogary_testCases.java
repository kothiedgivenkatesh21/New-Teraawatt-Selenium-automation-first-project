package Testcses;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Apputils.FakerUtils;
import Apputils.utils;
import library.login_Page;
import library.product_managemt_Categary;

public class product_managemt_Catogary_testCases extends utils {

	@Test
	public void product_Category() throws InterruptedException {
		
		String name = FakerUtils.getFirstName();
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		product_managemt_Categary.productmange();
		product_managemt_Categary.productmange_Categary();
		product_managemt_Categary.add_btn_category();
		product_managemt_Categary.Category_name(name);
		product_managemt_Categary.description(FakerUtils.getRandomDescription());
		product_managemt_Categary.disply_ord();
		product_managemt_Categary.productmange();
		product_managemt_Categary.logo("C:\\Users\\USER\\Downloads\\My_logo.JPEG");
		product_managemt_Categary.save();
		product_managemt_Categary.back();
		
		Thread.sleep(5000);
		
		lp.logout();
		
		
		
		
		Thread.sleep(5000);
	}
}
