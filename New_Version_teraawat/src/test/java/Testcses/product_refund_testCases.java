package Testcses;

import java.awt.List;
import java.time.Duration;
import java.util.Arrays;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Business;
import com.github.javafaker.Name;

import Apputils.FakerUtils;
import Apputils.utils;
import library.login_Page;
import library.product_managemt_Categary;
import library.product_refund;

public class product_refund_testCases extends utils {

	@Test
	public void refund_policy() throws InterruptedException {
		
		
		String name=FakerUtils.getCompanyName();
		String description=FakerUtils.getRandomDescription();
		
		login_Page lp=new login_Page();
		
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		product_refund.productmange();
		product_refund.productmange_refund();
		product_refund.add_btn_refund();
		product_refund.policy_name(name);
		
		java.util.List<WebElement> options =
		        driver.findElements(By.xpath("//span[contains(text(),'Is')]/preceding-sibling::button"));

		Random random = new Random();

		int selectedIndex = random.nextInt(options.size());

		options.get(selectedIndex).click();

		System.out.println("Selected option index: " + selectedIndex);

		int days = random.nextInt(30) + 1;

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement daysField;

		if (selectedIndex == 0) { // Refundable

		    daysField = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		                    By.xpath("//input[@placeholder='Refund Days']")
		            ));

		} else if (selectedIndex == 1) { // Replaceable

		    daysField = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		                    By.xpath("//input[@placeholder='Replace Days']")
		            ));

		} else { // Cancelable

		    daysField = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		                    By.xpath("//input[@placeholder='Cancelable Days']")
		            ));
		}

		daysField.sendKeys(String.valueOf(days));;
		
		Thread.sleep(5000);
		
		
		
		product_refund.description(description);
		product_refund.save();
		product_refund.back();
		
		Thread.sleep(5000);
		
		lp.logout();
		
		
		
		
	
		Thread.sleep(5000);
		
	}
}
