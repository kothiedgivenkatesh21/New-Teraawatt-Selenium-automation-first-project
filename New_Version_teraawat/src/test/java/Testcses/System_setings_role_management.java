package Testcses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.github.javafaker.Name;

import Apputils.utils;
import library.login_Page;

public class System_setings_role_management extends utils {

	@Test(invocationCount=2)
	public void Role_management() throws InterruptedException {
		
		
		
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Faker facke=new Faker();
		
           //Business faq_type=facke.business();
		String description = facke.lorem().sentence();
		
           
           Name role=facke.name();
           
           
          // Address answer=facke.address();
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		 
		driver.findElement(By.xpath("//span[text()='Settings']")).click();
		driver.findElement(By.xpath("//span[text()='Role Management']")).click();
		
		
		
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// wait for overlays
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".Toastify__toast")));
	 
			// locate button
			WebElement addUserBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='+ Add Role']")
							));
	 
			// scroll into view
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
	 
			// JS click (bypass UI issues)
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].click();", addUserBtn);
	 
		
		//driver.findElement(By.xpath("//span[text()=\"+ Add FAQ\"]"));
			
			driver.findElement(By.xpath("//input[@placeholder='Role Name']")).sendKeys(String.valueOf(role));
			System.out.println(role);
			
			driver.findElement(By.xpath("//textarea[@placeholder='Description']")).sendKeys(description);
		
			System.out.println(description);
			
			driver.findElement(By.xpath("//span[text()='Submit']")).click();
			
			driver.findElement(By.xpath("//button[contains(@class,'cursor-pointer') and .//*[name()='svg']]")).click();
			
			
			Thread.sleep(5000);
			
			lp.logout();
			
			Thread.sleep(3000);
	}
	
	
}
