package Testcses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Address;
import com.github.javafaker.Faker;
import com.github.javafaker.Options;

import Apputils.utils;
import library.login_Page;

public class Support_Managemt_FAQs extends utils {

	
	@Test
	public void FAQs() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Faker facke=new Faker();
		
           //Business faq_type=facke.business();
           
           Options question=facke.options();
           
           Address answer=facke.address();
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		 
		driver.findElement(By.xpath("//span[text()='Support Management']")).click();
		driver.findElement(By.xpath("//span[text()=\"FAQ's\"]")).click();
		
		
		
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// wait for overlays
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".Toastify__toast")));
	 
			// locate button
			WebElement addUserBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='+ Add FAQ']")
							));
	 
			// scroll into view
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
	 
			// JS click (bypass UI issues)
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].click();", addUserBtn);
	 
		
		//driver.findElement(By.xpath("//span[text()=\"+ Add FAQ\"]"));
		
		
		

		WebElement faqType = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//input[@placeholder='Faq Type']")
		    )
		);

		faqType.sendKeys("Test");
		
		
		//driver.findElement(By.xpath("//input[@placeholder='Faq Type']")).sendKeys(String.valueOf(faq_type));
		
		
		driver.findElement(By.xpath("//input[@placeholder='Question']")).sendKeys(String.valueOf(question));
		
		driver.findElement(By.xpath("//textarea[@placeholder='Answer']")).sendKeys(String.valueOf(answer));
		
		
		driver.findElement(By.xpath("//span[text()='Submit']")).click();
		
		driver.findElement(By.xpath("//button[contains(@class,'cursor-pointer') and .//*[name()='svg']]")).click();
		
		
		Thread.sleep(5000);
		
		lp.logout();
		
		Thread.sleep(3000);
	}
	
		
}
