package library;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Apputils.utils;

public class product_management extends utils {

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
	
	public static void add_Brand() {
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// wait for overlays
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
				By.cssSelector(".Toastify__toast")
				));
 
		// locate button
		WebElement addUserBtn = wait.until(
				ExpectedConditions.presenceOfElementLocated(
						By.xpath("//span[text()='+ Add Brand']")
						));
 
		// scroll into view
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
 
		// JS click (bypass UI issues)
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].click();", addUserBtn);
 
	}
		
		/* wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated( By.xpath("//div[contains(@class,'Toastify__toast')]")));

		driver.findElement(By.xpath("//span[text()='+ Add Brand']")).click();*/
	
//============================================================================================
	public static void Brand_name(String brand_name) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='brandName']")));
		proMgmt.sendKeys(brand_name);
		System.out.println("Brand name ="+brand_name);
	}
//==============================================================================================
	
	public static void slug(String slug) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='slug']")));
		proMgmt.sendKeys(slug);
	}
//===============================================================================================
	

	public static void country(String country) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[1]/div[3]/div/input")));
		proMgmt.sendKeys(country);
		System.out.println("Country ="+country);
	}
//=============================================================================================
	
	public static void description(String discription) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[1]/div[4]/div/textarea")));
		proMgmt.sendKeys(discription);
		System.out.println("Discription ="+discription);
	}
//=============================================================================================
	
	public static void brand_logo(String brand_logo) {
		
		
		WebElement upload =
		        driver.findElement(By.xpath("//input[@type='file']"));

		upload.sendKeys(brand_logo);
		System.out.println("Brand logo Uploded");
	/*	WebElement upload = driver.findElement(
		        By.xpath("//span[text()='Choose file']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript( "arguments[0].style.display='block'; arguments[0].style.visibility='visible';",upload);

		upload.sendKeys(brand_logo);*/
	}
//================================================================================================
	
	public static void save() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement saveBtn = wait.until(
		        ExpectedConditions.presenceOfElementLocated(
		                By.xpath("//span[text()='Save']")));

		// Scroll to Save button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", saveBtn);

		Thread.sleep(1000);

		// Click Save
		saveBtn.click();
		System.out.println("============================================================");
	}
	


public static void back() {
	wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div/button")));
	
	
	
	
	TC.click();
	System.out.println("================================================================");

};

}
