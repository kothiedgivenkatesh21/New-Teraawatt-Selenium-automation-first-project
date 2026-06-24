package library;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Business;
import com.github.javafaker.Name;

import Apputils.utils;

public class product_refund extends utils{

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
	
	public static void productmange_refund() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Refund Policy']")));
		proMgmt.click();
		System.out.println("REFUND POLICY");
	}
//===============================================================================================
	
	public static void add_btn_refund() {
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// wait for overlays
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
				By.cssSelector(".Toastify__toast")
				));

		// locate button
		WebElement addUserBtn = wait.until(
				ExpectedConditions.presenceOfElementLocated(
						By.xpath("//span[text()='+ Add Refund Policy']")
						));

		// scroll into view
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);

		// JS click (bypass UI issues)
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].click();", addUserBtn);

	}
	
	
//=============================================================================================
	
	public static void policy_name(String name) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder=\"Policy Name\"]")));
		proMgmt.sendKeys(name);
		System.out.println("REFUND POLICY Name="+name);
	}
//==============================================================================================
	public static void redio_btn() {
		java.util.List<WebElement> options =
		        driver.findElements(By.xpath("//span[contains(text(),'Is')]/preceding-sibling::button"));

		Random random = new Random();

		// Select random policy
		options.get(random.nextInt(options.size())).click();

		// Enter random days (1-30)
		int days = random.nextInt(30) + 1;

		//driver.findElement(By.xpath("//input[@placeholder='Refund Days']"))
		  //    .sendKeys(String.valueOf(days));
		options.get(new Random().nextInt(options.size())).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement daysField = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//input[@placeholder='Refund Days']")
		    )
		);

		daysField.sendKeys("10");

		System.out.println("Selected days: " + days);
	}
//=====================================================================================
	
	public static void  description(String randomDescription)  {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@name='terms']")));
		proMgmt.sendKeys(randomDescription);
		System.out.println("Discription ="+randomDescription);
		
	}
	
	
	
	
	
	
	
	
	
//=========================================================================================	
	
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

	}

	

	

}
