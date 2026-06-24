package Testcses;

import org.testng.annotations.Test;

import Apputils.FakerUtils;
import Apputils.utils;
import library.login_Page;
import library.partnermangemt;

public class partnermanegemt_TCandTM_female_vendor_testcses extends utils {
	
	@Test
	public void partnermanegemte_male() throws InterruptedException {
		
		

		String firstName = FakerUtils.getFirstName();
		String lastName=FakerUtils.getLastName();
		String phoneNumber=FakerUtils.getPhoneNumber();
		String contact_person=FakerUtils.getCompanyName();
		String gmail=FakerUtils.getEmail();
		String gst=FakerUtils.number();
		String vendor_name=FakerUtils.vendorName();
		
		
		
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		
		partnermangemt.partnermange();
		partnermangemt.partnermanegemt_TC();
		partnermangemt.Addvendor();
		partnermangemt.partnermanegemt_TMandTC();
		partnermangemt.vendorName(vendor_name);
		partnermangemt.brandName("Venky_Goud");
		partnermangemt.brand_logo("C:\\Users\\USER\\Downloads\\My_logo.JPEG");
		partnermangemt.pan_num("SVEAS1234H");
		partnermangemt.gst_num(gst);
		partnermangemt.f_name(firstName);
		partnermangemt.l_name(lastName);
		partnermangemt.gender_female();
		partnermangemt.contact_person(contact_person);
		partnermangemt.phnumver(phoneNumber);
		partnermangemt.G_mail(gmail);
		partnermangemt.Save_btn();
		partnermangemt.back();
		Thread.sleep(5000);
		lp.logout();
		
		System.out.println("Testpasse -partnermanegemt_TC_TM_Female_vendor_testcses");
		
		
		Thread.sleep(5000);
	}

}
