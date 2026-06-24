package Testcses;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Apputils.utils;
import library.login_Page;

public class Admin_login_using_DP extends utils {

	@DataProvider
	public Object[][] login_data(){
		return new Object[][] {
			{"abc","12345"},
			{"as1234","5432"},
			{"teraawatt2025@gmail.com","SuperAdmin123!"}
		};
	}
	
	@Test(dataProvider="login_data")
	public void admin_login(String email,String pwd) {
		
		login_Page lp=new login_Page();
		lp.login(email, pwd);
		//lp.logout();
		
		 if (lp.isOtpDisplayed()) {
		        System.out.println("PASS : Login Successful for -> " + email);
		    } else {
		        System.out.println("FAIL : Login Failed for -> " + pwd);
		    }
	
	
	
	    boolean status = lp.login(email,pwd);

	    if(status)
	    {
	        System.out.println("Login_valid");

	        lp.logout();   // logout only for valid login
	    }
	    else
	    {
	        System.out.println("Login_invalid");
	    }
	
	}
}
