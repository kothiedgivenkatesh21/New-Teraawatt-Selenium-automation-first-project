package Apputils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class utils {

	public static WebDriver driver;
	public  static String url="https://devsuperadmin.teraawatt.com/teraamart";
	
	@BeforeTest
	public void launchApp() {
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
	}
	
	
	@AfterTest
	public  void closeApp() {
		if(driver !=null) {
			driver.close();
		}
	}
}
