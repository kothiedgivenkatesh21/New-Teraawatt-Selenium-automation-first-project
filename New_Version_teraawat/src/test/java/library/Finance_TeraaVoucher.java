package library;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Apputils.utils;

public class Finance_TeraaVoucher extends utils {

public static WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));;
	
	public static void Traavoucher1() {
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement teraVoucher = driver.findElement(By.xpath("//span[text()='TeraaVouchers']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", teraVoucher);

		teraVoucher.click();
		
		System.out.println("==========================================================");
		System.out.println("FINANCE - TERAAVOUCHER");
		System.out.println("==========================================================");
	}

//========================================================================================================================
	
	public static void add_voucher() {
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			// wait for overlays
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".Toastify__toast")));
	 
			// locate button
			WebElement addUserBtn = wait.until(ExpectedConditions.presenceOfElementLocated(	By.xpath("//*[text()='Create Voucher']")
							));
	 
			// scroll into view
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].scrollIntoView(true);", addUserBtn);
	 
			// JS click (bypass UI issues)
			((JavascriptExecutor) driver)
			.executeScript("arguments[0].click();", addUserBtn);
	}
//============================================================================================================================
	public static void voucher_name(String voucher_name) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Voucher Name']"))).sendKeys(voucher_name);
	}

//=============================================================================================================================	
	public static void voucher_code(String Voucher_code) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Voucher Code (Optional)']"))).sendKeys(Voucher_code);
	}
//===============================================================================================================================
	public static void dropdown_finance() {
		/*WebElement dropdownElement =
		        driver.findElement(By.xpath("//button[@type='button']"));

		Select select = new Select(dropdownElement);

		// get all options
		List<WebElement> options = select.getOptions();

		// remove first option if it's like "Select category"
		Random random = new Random();
		int index = random.nextInt(options.size());

		// select random option
		select.selectByIndex(index);*/
		// Open dropdown
		driver.findElement(By.xpath("//button[@type='button']")).click();

		// Get all options
		List<WebElement> options = driver.findElements(
		    By.xpath("//div[contains(@class,'cursor-pointer')]")
		);

		// Random selection
		Random rand = new Random();
		int index = rand.nextInt(options.size());

		// Click random option
		options.get(index).click();
	}
//=============================================================================================================================
	public static void voucher_description() {
		/*wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement proMgmt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Description/Terms & Conditions']")));
		proMgmt.sendKeys(discription);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement desc = wait.until(  ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//textarea[contains(@placeholder,'Description')]")
		    )
		);

		desc.clear();
		desc.sendKeys("Test data");
		System.out.println("Discription ="+discription);
		
		
		By descLocator = By.xpath("//textarea[contains(@placeholder,'Description')]");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// always re-locate fresh element
		WebElement desc = wait.until(
		    ExpectedConditions.refreshed(
		        ExpectedConditions.visibilityOfElementLocated(descLocator)
		    )
		);

		desc.clear();
		desc.sendKeys(discription);
		
		
		By descLocator = By.xpath("//textarea[contains(@placeholder,'Description')]");

		int attempts = 0;

		while (attempts < 3) {
		    try {
		        WebElement desc = driver.findElement(descLocator);
		        desc.clear();
		        desc.sendKeys(discription);
		        break;
		    } catch (StaleElementReferenceException e) {
		        attempts++;
		    }
		}
		 */
		
		
		By descLocator = By.xpath("//textarea[contains(@placeholder,'Description')]");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement desc = wait.until(
		    ExpectedConditions.elementToBeClickable(descLocator)
		);

		desc.click();
		desc.sendKeys("Automation Data");
	}
//==============================================================================================================================
	public static void voucher_logo(String brand_logo) {
		WebElement upload =
		        driver.findElement(By.xpath("//input[@type='file']"));

		upload.sendKeys(brand_logo);
		System.out.println("Brand logo Uploded");
	}
//=====================================================================================================================================
	public static void vocher_pricing() {
		System.out.println("=========================================================================");
		System.out.println("               VOUCHER DATA");
		
		//voucher Face value
		
		WebElement field = driver.findElement(By.xpath("//input[@placeholder='Face Value (₹)']"));

		field.click();
		field.clear();

		int randomNumber = new Random().nextInt(50) + 1;

		field.sendKeys(String.valueOf(randomNumber));
		System.out.println("Value = "+randomNumber);
		
		
		
		//Total usage
		WebElement limet=driver.findElement(By.xpath("//input[@placeholder='Total Usage Limit']"));
		limet.click();
		limet.clear();
		int randomNum=new Random().nextInt(40)+1;
		limet.sendKeys(String.valueOf(randomNum));
		System.out.println("Total usage = "+randomNum);
		
		
		//Discount percet
		WebElement dis=driver.findElement(By.xpath("//input[@placeholder='Discount Percent (%)']"));
		dis.click();
		dis.clear();
		int randN=new Random().nextInt(40)+1;
		dis.sendKeys(String.valueOf(randN));
		System.out.println("Discount percet = "+randN);
		
		
		
		//Perday limit
		WebElement p_limit=driver.findElement(By.xpath("//input[@placeholder='Per Day Limit']"));
		p_limit.click();
		p_limit.clear();
		int rand=new Random().nextInt(40)+1;
		dis.sendKeys(String.valueOf(rand));
		System.out.println("Perday Limit = "+rand);
		
		
	}
	
	public static void voucher_validity() {
		
		System.out.println("====================================================================");
		System.out.println("                 Validity & Expire");
		
		driver.findElement(By.xpath("//span[text()='Validity / Expiry']")).click();
		
		
	}
//=========================================================================================================================
	
	/*public static void calender_validity_from() {
		Random rand = new Random();

		// 1. Open calendar
		driver.findElement(By.xpath("//span[text()='Select Valid From Date']")).click();

		// 2. Month
		WebElement month = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[1]/div[2]/div[1]/div/select[1]"));
		Select selectMonth = new Select(month);
		selectMonth.selectByIndex(rand.nextInt(selectMonth.getOptions().size()));

		// 3. Year
		WebElement year = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[1]/div[2]/div[1]/div/select[2]"));
		Select selectYear = new Select(year);
		selectYear.selectByIndex(rand.nextInt(selectYear.getOptions().size()));

		// 4. Date
		List<WebElement> dates = driver.findElements(
		    By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[1]/div[2]/div[3]")
		);

		dates.get(rand.nextInt(dates.size())).click();
	}
//=============================================================================================================================
	
	public static void calender_validity_To() {
		Random rand = new Random();

		// 1. Open calendar
		driver.findElement(By.xpath("//span[text()='Select Valid To Date']")).click();

		// 2. Month
		WebElement month = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[2]/div[2]/div[1]/div/select[1]"));
		Select selectMonth = new Select(month);
		selectMonth.selectByIndex(rand.nextInt(selectMonth.getOptions().size()));

		// 3. Year
		WebElement year = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[2]/div[2]/div[1]/div/select[2]"));
		Select selectYear = new Select(year);
		selectYear.selectByIndex(rand.nextInt(selectYear.getOptions().size()));

		// 4. Date
		List<WebElement> dates = driver.findElements(
		    By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div[3]/div[3]/div[2]/div[2]/div[3]")
		);

		dates.get(rand.nextInt(dates.size())).click();
	}
	*/
	
	static int fromDateIndex = -1;
	static Random rand = new Random();

	public static void calender_validity_from_to() {

	    // =========================
	    // FROM DATE
	    // =========================

	    driver.findElement(By.xpath("//span[text()='Select Valid From Date']")).click();

	    Select selectMonth = new Select(
	        driver.findElement(By.xpath("//*[@id='root']//div[1]//select[1]"))
	    );
	    selectMonth.selectByIndex(rand.nextInt(selectMonth.getOptions().size()));

	    Select selectYear = new Select(
	        driver.findElement(By.xpath("//*[@id='root']//div[1]//select[2]"))
	    );
	    selectYear.selectByIndex(rand.nextInt(selectYear.getOptions().size()));

	    By dateLocator = By.xpath("//div[contains(@class,'day')]");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    List<WebElement> dates = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(dateLocator)
	    );

	    if (dates.isEmpty()) {
	        throw new RuntimeException("Calendar not loaded properly");
	    }

	    int index = new Random().nextInt(dates.size());
	    dates.get(index).click();

	    // small wait for UI refresh
	    try { Thread.sleep(1000); } catch (Exception e) {}



	    // =========================
	    // TO DATE
	    // =========================

	    driver.findElement(By.xpath("//span[text()='Select Valid To Date']")).click();

	    Select selectMonthTo = new Select(
	        driver.findElement(By.xpath("//*[@id='root']//div[2]//select[1]"))
	    );
	    selectMonthTo.selectByIndex(rand.nextInt(selectMonthTo.getOptions().size()));

	    Select selectYearTo = new Select(
	        driver.findElement(By.xpath("//*[@id='root']//div[2]//select[2]"))
	    );
	    selectYearTo.selectByIndex(rand.nextInt(selectYearTo.getOptions().size()));

	    List<WebElement> datesTo = driver.findElements(
	        By.xpath("//*[@id='root']//div[2]//div[contains(@class,'day')]")
	    );

	    int toIndex = rand.nextInt(datesTo.size());

	    // ensure TO > FROM
	    if (fromDateIndex != -1 && toIndex <= fromDateIndex) {
	        toIndex = fromDateIndex + 1;

	        if (toIndex >= datesTo.size()) {
	            toIndex = datesTo.size() - 1;
	        }
	    }

	    datesTo.get(toIndex).click();
	}
//==========================================================================================================================
	
	public static void voucher_min_max() {
		
		driver.findElement(By.xpath("//span[text()='Min/Max Values']")).click();
		
		
		WebElement dis=driver.findElement(By.xpath("//input[@placeholder='Min Purchase Amount (₹)']"));
		dis.click();
		dis.clear();
		int randN=new Random().nextInt(40)+1;
		dis.sendKeys(String.valueOf(randN));
		System.out.println("Min purchase = "+randN);
		
		
		
		//Perday limit
		WebElement p_limit=driver.findElement(By.xpath("//input[@placeholder='Max Purchase Amount (₹)']"));
		p_limit.click();
		p_limit.clear();
		int rand=new Random().nextInt(40)+1;
		dis.sendKeys(String.valueOf(rand));
		System.out.println("Max Purchase = "+rand);
	}
	
}
