package Testcses;



	import java.time.Duration;
	 
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;
	 
	import com.github.javafaker.Faker;
	 
	public class Terravocher_test_Cases{
		WebDriver driver;
		Faker faker;
	 
		@BeforeMethod
		public void login() throws InterruptedException {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://devsuperadmin.teraawatt.com/teraamart");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.findElement(By.xpath("//input[@placeholder='Email Id']")).sendKeys("teraawatt2025@gmail.com");
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("SuperAdmin123!");
			driver.findElement(By.xpath("(//span[text()='Login'])[2]")).click();
			String otp = "123456";
			for(int i = 0; i < otp.length(); i++) {
				driver.findElement(By.xpath("//input[@id='otp-input-" + i + "']")) .sendKeys(String.valueOf(otp.charAt(i)));
			}
			
			driver.findElement(By.xpath("//span[text()='Verify & Continue']")).click();
			Thread.sleep(3000);
			
		}
		@Test(invocationCount=3)
		public void logins() throws InterruptedException {
			faker = new Faker();
	 
			String voucherName = faker.commerce().promotionCode();
			String voucherCode = faker.code().asin();
			String description = faker.lorem().sentence(10);
			String faceValue = String.valueOf(faker.number().numberBetween(100, 5000));
			String discountPercent = String.valueOf(faker.number().numberBetween(5, 50));
			String totalUsageLimit = String.valueOf(faker.number().numberBetween(100, 10000));
			String perDayLimit = String.valueOf(faker.number().numberBetween(1, 100));
			Thread.sleep(3000);
			driver.findElement(By.xpath("//span[text()='TeraaVouchers']")).click();
			driver.findElement(By.xpath("//div[text()='Create Voucher']")).click();
			driver.findElement(By.xpath("//input[@placeholder='Voucher Name']")).sendKeys(voucherName);
			driver.findElement(By.xpath("//input[@placeholder='Voucher Code (Optional)']")).sendKeys(voucherCode);
			driver.findElement(By.xpath("//span[text()='Voucher Type']")).click();
			driver.findElement(By.xpath("//div[text()='WEEKEND']")).click();
//			 pricing
			driver.findElement(By.xpath("//input[@placeholder='Face Value (₹)']")).sendKeys(faceValue);
			driver.findElement(By.xpath("//input[@placeholder='Discount Percent (%)']")).sendKeys(discountPercent);
			driver.findElement(By.xpath("//input[@placeholder='Total Usage Limit']")).sendKeys(totalUsageLimit);
			driver.findElement(By.xpath("//input[@placeholder='Per Day Limit']")).sendKeys(perDayLimit);
			Thread.sleep(2000);
//			validity /expriy
			driver.findElement(By.xpath("//span[text()='Validity / Expiry']")).click();
			driver.findElement(By.xpath("//span[text()='Select Valid From Date']")).click();
			driver.findElement(By.xpath("//button[text()='2']")).click();
			driver.findElement(By.xpath("//span[text()='Select Valid To Date']")).click();
			driver.findElement(By.xpath("//button[text()='30']")).click();
	//   Min/Max Values
	driver.findElement(By.xpath("//span[text()='Min/Max Values']")).click();
			
			
			driver.findElement(By.xpath("//span[text()='Save']")).click();
			 driver .close();
	 
	 
	 
		
	}
	 
	 
	
	 
}
