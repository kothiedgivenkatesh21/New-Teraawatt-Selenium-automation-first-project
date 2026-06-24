package Testcses;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.github.javafaker.Name;

import Apputils.utils;
import library.login_Page;

public class Support_management_tickts extends utils {

	@Test
	public void Tickets() throws InterruptedException {
		
	//	driver.manage().wait(20);
		
		Faker facke=new Faker();
		
		Name seach_data=facke.name();
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		 
		driver.findElement(By.xpath("//span[text()='Support Management']")).click();
		driver.findElement(By.xpath("//span[text()='Tickets']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@placeholder='Search here']")).sendKeys(String.valueOf(seach_data));
		
		Thread.sleep(5000);
		
		lp.logout();
		
		Thread.sleep(5000);
	}
}
