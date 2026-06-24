package library;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Apputils.utils;

public class partnermangemt extends utils {
	
	public static WebDriverWait wait;
	
	public static void partnermange() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement ptrMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Partner Management']")));
		ptrMgmt.click();
		
		System.out.println("=======================================================");
		System.out.println("PARTNER_MANEGEMENT");
		System.out.println("========================================================");
	}
//==============================================================================================
	
	
	public static void partnermanegemt_TC() {
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='TeraaCharge']")));
		
		TC.click();
		System.out.println("TERAA CHARGE");
	}
//===============================================================================================
	
public static void partnermanegemt_TM() {
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='TeraaMart']")));
		
		TC.click();
		System.out.println("TERAA MART");
	}
//===============================================================================================

public static void partnermanegemt_TMandTC() {
	
	wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[1]/div[1]/div/label[2]/div")));
	
	TC.click();
	
	System.out.println("TERAA CHARGE & TERAA MART ");
}

//==============================================================================================
	
	public static void Addvendor() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// wait for overlays
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
				By.cssSelector(".Toastify__toast")
				));
 
		// locate button
		WebElement addUserBtn = wait.until(
				ExpectedConditions.presenceOfElementLocated(
						By.xpath("//div[text()='+ Add Vendor']")
						));
 
		// scroll into view
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
 
		// JS click (bypass UI issues)
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].click();", addUserBtn);
 
	}
		
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'Toastify__toast')]")
		));

		//driver.findElement(By.xpath("//div[contains(text(),'Add Vendor')]")).click();
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='+ Add Vendor']")));
		
		TC.click();*/
		
	
//===============================================================================================
	
	public static void vendorName(String fname) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='legalNttName']")));
		
		TC.click();
		
		TC.sendKeys(fname);
		System.out.println("Vendor name="+fname);
	}
//=============================================================================================
	
	public static void brandName(String bname) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='brandName']")));
		
		TC.click();
		
		TC.sendKeys(bname);
		System.out.println("Brand Name="+bname);
	}
//=============================================================================================
	
	public static void brand_logo(String bname) {
		WebElement upload = driver.findElement(
		        By.xpath("//input[@type='file']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript( "arguments[0].style.display='block'; arguments[0].style.visibility='visible';",upload);

		upload.sendKeys(bname);
		System.out.println("Brand Logo Uploded");
	}
//==============================================================================================

	public static void pan_num(String pan_num) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='panNumber']")));
		
		TC.click();
		
		TC.sendKeys(pan_num);
		System.out.println("Pan Number"+pan_num);
	}
//=============================================================================================

	public static void gst_num(String gst_num) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='gstNumber']")));
		
		TC.click();
		
		TC.sendKeys(gst_num);
		System.out.println("GST number"+gst_num);
	}
//==============================================================================================
	
	public static void f_name(String F_name) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='firstName']")));
		
		TC.click();
		
		TC.sendKeys(F_name);
		System.out.println("First name"+F_name);
	}
//=============================================================================================
	
	public static void l_name(String L_name) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='lastName']")));
		
		TC.click();
		
		TC.sendKeys(L_name);
		System.out.println("Last name"+L_name);
	}
//===========================================================================================

	public static void gender_male() {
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
	}
	
//==============================================================================================
	
	public static void contact_person(String contact_person) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='contactPerson']")));
		
		TC.click();
		
		TC.sendKeys(contact_person);
		System.out.println("Contact person"+contact_person);
	}
//==============================================================================================
	public static void phnumver(String phonenumber) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='phoneNumber']")));
		
		TC.click();
		
		TC.sendKeys(phonenumber);
		
		WebElement verify=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Verify']")));
		verify.click();
		
		String otp = "123456"; // e.g., "583921"

		for (int i = 0; i < 6; i++) {
		    driver.findElement(By.id("phone-otp-" + i))
		          .sendKeys(String.valueOf(otp.charAt(i)));
		}
		

		WebElement otp_verify=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Verify OTP']")));
		
		otp_verify.click();
		System.out.println("Mobile number ="+phonenumber);
	}
//===========================================================================================

	public static void G_mail(String gmail) {
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='email']")));
		
		
		
		
		TC.click();
		
		TC.sendKeys(gmail);
		
		WebElement verify=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[2]/div[5]/div/button")));
		verify.click();
		
		String otp = "123456"; // e.g., "583921"

		for (int i = 0; i < 6; i++) {
		    driver.findElement(By.id("email-otp-" + i))
		          .sendKeys(String.valueOf(otp.charAt(i)));
		}
		
		WebElement otp_verify=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/form/div[1]/div[2]/div[5]/div[2]/div[3]/button/span")));
		
		otp_verify.click();
		System.out.println("G mail ="+gmail);
	}
//==============================================================================================
	
	public static void Save_btn() throws InterruptedException {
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
	}
//=============================================================================================
	
	public static void back() {
	
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement TC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div/button")));
		
		
		
		
		TC.click();
		System.out.println("================================================================");
	}
	
	
}
