package Testcses;

import org.testng.annotations.Test;

import Apputils.utils;
import library.login_Page;

public class login_page_testcses extends utils  {

	@Test
	public void Admin_with_valid_login() throws InterruptedException {
		
		
		login_Page lp=new login_Page();
		
		lp.login("teraawatt2025@gmail.com", "SuperAdmin123!");
		
		Thread.sleep(5000);
		lp.logout();
		
	}
}
