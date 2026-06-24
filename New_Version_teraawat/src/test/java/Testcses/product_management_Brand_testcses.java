package Testcses;

import java.util.Random;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import Apputils.FakerUtils;
import Apputils.utils;
import library.login_Page;
import library.product_management;

public class product_management_Brand_testcses extends utils {

	
	@Test
	public void productmanagemt() throws InterruptedException {
		
		


		
		String brand_name=FakerUtils.getCompanyName();
		String gmail=FakerUtils.getEmail();
		String gst=FakerUtils.number();
		String slug=FakerUtils.vendorName();
		
		String country=FakerUtils.country();

		//FakerUtils.getRandomDescription();


		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		product_management.productmange();
		product_management.productmange_Brand();
		product_management.add_Brand();
		product_management.Brand_name(brand_name);
		product_management.slug(slug);
		product_management.country(country);
		product_management.description(FakerUtils.getRandomDescription());
		product_management.brand_logo("C:\\Users\\USER\\Downloads\\My_logo.JPEG");
		product_management.save();
		product_management.back();
		lp.logout();
		
		Thread.sleep(5000);
		
	}
}
