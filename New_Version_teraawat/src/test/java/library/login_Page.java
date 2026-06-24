package library;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Apputils.utils;

public class login_Page extends utils {
	
	
	 
	
	public boolean login(String uid,String pwd) {
	WebElement email=	driver.findElement(By.xpath("//*[@placeholder=\"Email Id\"]"));
	email.clear();
	email.sendKeys(uid);
	
	WebElement password=	driver.findElement(By.xpath("//*[@placeholder=\"Password\"]"));
	password.clear();
	password.sendKeys(pwd);
	
		driver.findElement(By.xpath("//button[.//span[text()='Login']]")).click();
		
		//driver.findElement(By.xpath("//*[@class=\"flex justify-center mb-3 gap-1.5\"]")).sendKeys("123456");
		
		try
	    {
			
			driver.findElement(By.id("otp-input-0")).sendKeys("123456");
			driver.findElement(By.xpath("//span[contains(normalize-space(), 'Verify & Continue')]")).click();
			
	       WebDriverWait wait =
	                new WebDriverWait(driver, Duration.ofSeconds(5));

	        wait.until(ExpectedConditions.visibilityOfElementLocated
	                (By.xpath("//span[text()='Dashboard']"))); 
			
			
	        System.out.println("Login_valid");

	        return true;
	    }
	    catch(Exception e)
	    {
	    	System.out.println("Login_invalid");
	        return false;
	    }
		
			
	}
	
	
	public void logout() {
		WebDriverWait wait =  new WebDriverWait( driver, Duration.ofSeconds(20));

		WebElement log =      wait.until(  ExpectedConditions.elementToBeClickable(  By.xpath( "//span[text()='Super admin']") ));

		log.click();
		
	WebElement	out=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Logout']")));
	out.click();
	}


	public boolean isOtpDisplayed() {

	    try {
	        return driver.findElement(By.id("otp-input-0")).isDisplayed();
	    }
	    catch (Exception e) {
	        return false;
	    }
	}
}
