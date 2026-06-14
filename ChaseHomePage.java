package com.ChaseTest;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.ChasePages.LoginChase;

import Helper.BrowserFactory;

 
public class ChaseHomePage {
	@Test

	 public void CheckValidUser() throws Exception {

	        WebDriver driver = BrowserFactory.BrowserOptions(
	                "chrome", "https://www.chase.com/");

	        LoginChase loginPageEasyCal = PageFactory.initElements(driver, LoginChase.class);
	        
	        Thread.sleep(5000);

	        
	        loginPageEasyCal.login_EasyCal(" advi", "advi@123");
	    }
	}
