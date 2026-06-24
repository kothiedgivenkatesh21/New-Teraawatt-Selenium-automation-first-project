package Testcses;

import org.testng.annotations.Test;

import Apputils.FakerUtils;
import Apputils.utils;
import library.Finance_TeraaVoucher;
import library.login_Page;

public class Finance_TeraaVoucher_testCases extends utils {

	//FakerUtils.getRandomDescription()
	
	@Test
	public void Finance_teraavocher() throws InterruptedException {
		
		login_Page lp=new login_Page();
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		Finance_TeraaVoucher.Traavoucher1();
		Finance_TeraaVoucher.add_voucher();
		Finance_TeraaVoucher.voucher_name("voucher name");
		Finance_TeraaVoucher.voucher_code("TEA!@#");
		Finance_TeraaVoucher.dropdown_finance();
		Finance_TeraaVoucher.voucher_description();
		Finance_TeraaVoucher.voucher_logo("C:\\Users\\USER\\Downloads\\My_logo.JPEG");
		Finance_TeraaVoucher.vocher_pricing();
		Finance_TeraaVoucher.voucher_validity();
		Finance_TeraaVoucher.calender_validity_from_to();
		//Finance_TeraaVoucher.calender_validity_To();
		Finance_TeraaVoucher.voucher_min_max();
		
		Thread.sleep(5000);
		
		
	}
}
