package library;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Apputils.utils;

public class product_management_Brand_serch_btn extends utils {
	
public static WebDriverWait wait;
	
	public static void productmange() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Product Management']")));
		proMgmt.click();
		System.out.println("==========================================================");
		System.out.println("PRODUCT MANAGEMENT");
		System.out.println("==========================================================");
	}
//=============================================================================================
	
	public static void productmange_Brand() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Brand']")));
		proMgmt.click();
		System.out.println("BRAND");
	}
//===============================================================================================

	
	public static void serch_data(String srch_data) {
		driver.findElement(By.xpath("//input[@placeholder='Search here']")).sendKeys(srch_data);
	}
}
