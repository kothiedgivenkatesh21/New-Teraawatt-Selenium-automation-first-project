package library;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Apputils.utils;

public class product_managemt_Categary extends utils {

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
	
	public static void productmange_Categary() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Categories']")));
		proMgmt.click();
		System.out.println("Categories");
	}
//===============================================================================================

	public static void add_btn_category() {
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// wait for overlays
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
				By.cssSelector(".Toastify__toast")
				));
 
		// locate button
		WebElement addUserBtn = wait.until(
				ExpectedConditions.presenceOfElementLocated(
						By.xpath("//span[text()='+ Add Category']")
						));
 
		// scroll into view
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
 
		// JS click (bypass UI issues)
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].click();", addUserBtn);
 
	}
 
	
//=================================================================================================

public static void Category_name(String Cat_name) {
	wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='categoryName']")));
	proMgmt.sendKeys(Cat_name);
	System.out.println("Category Name ="+Cat_name);
}
//====================================================================================

public static void description(String discription) {
	wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@name='description']")));
	proMgmt.sendKeys(discription);
	System.out.println("Discription ="+discription);
}
//====================================================================================

public static void disply_ord() {
	
	driver.findElement(By.xpath("//input[@name='displayOrder']")).sendKeys("45");
	
	/*WebElement upArrow = driver.findElement(By.xpath("//input[@name='displayOrder']"));
	Random random = new Random();
	int clicks = random.nextInt(10) + 1;

	for (int i = 0; i < clicks; i++) {
	    upArrow.click();
	}*/
}
//==================================================================================

public static void parent_category() {
	WebElement dropdownElement =
	        driver.findElement(By.name("parentCategoryId"));

	Select select = new Select(dropdownElement);

	// get all options
	List<WebElement> options = select.getOptions();

	// remove first option if it's like "Select category"
	Random random = new Random();
	int index = random.nextInt(options.size());

	// select random option
	select.selectByIndex(index);
}
//==========================================================================================

public static void logo(String C_logo) {
	WebElement upload =
	        driver.findElement(By.xpath("//input[@type='file']"));

	upload.sendKeys(C_logo);
	System.out.println("Brand logo Uploded");
}
//============================================================================================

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
//========================================================================================

public static void back() {
wait = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div/button")));




TC.click();
System.out.println("================================================================");

};



}
