package Testcses;

import java.awt.List;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.github.javafaker.Name;
import com.github.javafaker.PhoneNumber;

import Apputils.utils;
import library.login_Page;

public class System_setings_add_female_employee extends utils {

	
	
	@Test
	public void Add_employee() throws InterruptedException {
		
		
		
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Faker facke=new Faker();
		
           //Business faq_type=facke.business();
		String description = facke.lorem().sentence();
		
           
           Name first_name=facke.name();
           
           Name last_name=facke.name();
           
           String email=first_name+"." +last_name+"@gmail.com";
           
           PhoneNumber phone_number=facke.phoneNumber();
           
          // Address answer=facke.address();
           
//===========================================================================================================================
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		 
		driver.findElement(By.xpath("//span[text()='Settings']")).click();
		driver.findElement(By.xpath("//span[text()='Employee Management']")).click();
		
		
		
//=========================================================================================================================
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// wait for overlays
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".Toastify__toast")));
	 
			// locate button
			WebElement addUserBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='+ Add Employee']")
							));
	 
			// scroll into view
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
	 
			// JS click (bypass UI issues)
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].click();", addUserBtn);
	 
//=========================================================================================================================		
		//driver.findElement(By.xpath("//span[text()=\"+ Add FAQ\"]"));
			driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(String.valueOf(first_name));
			driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(String.valueOf(last_name));
			
			
			 wait =  new WebDriverWait( driver, Duration.ofSeconds(20));

			WebElement searchBtn =      wait.until(  ExpectedConditions.elementToBeClickable(  By.xpath( "//*[@id=\"root\"]/div/div[3]/main/div/div/div[2]/div[1]/div/div[3]/div[2]/button") ));

			searchBtn.click();
			System.out.println("Gender = feMale");
			
			/*public static void gender_male() {
				WebDriverWait wait =  new WebDriverWait( driver, Duration.ofSeconds(20));

				WebElement searchBtn =      wait.until(  ExpectedConditions.elementToBeClickable(  By.xpath( "//button[.//*[contains(@class,'MuiSvgIcon-root')]]") ));

				searchBtn.click();
				System.out.println("Gender = Male");
			}
		//==============================================================================================
			
			public static void gender_female() {
				WebDriverWait wait =  new WebDriverWait( driver, Duration.ofSeconds(20));

				WebElement searchBtn =      wait.until(  ExpectedConditions.elementToBeClickable(  By.xpath( "//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[2]/div[2]/button[2]") ));

				searchBtn.click();
				System.out.println("Gender = Female");
			}*/
//=======================================================================================================================
			
			driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys(email);
			
			driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys(String.valueOf(phone_number));
			
			
			driver.findElement(
				    By.xpath("//span[text()='Select Role']")
				).click();

				Thread.sleep(1000);

				
				
				  java.util.List<WebElement> options =
				            driver.findElements(By.xpath("//button[@type='button']//span"));

				    if(options.size() > 0) {

				        Random random = new Random();

				        WebElement option =
				                options.get(random.nextInt(options.size()));

				        System.out.println("Selected: " + option.getText());

				        option.click();
				    }

				    //Thread.sleep(5000);
				    
				    driver.findElement(By.xpath("//span[text()='Submit']")).click();
					
					driver.findElement(By.xpath("//button[contains(@class,'cursor-pointer') and .//*[name()='svg']]")).click();
					
					
					Thread.sleep(5000);
					
					lp.logout();
					
					Thread.sleep(3000);
	}
}
