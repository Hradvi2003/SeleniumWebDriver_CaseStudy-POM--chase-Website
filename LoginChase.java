package com.ChasePages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginChase {

 

	     WebDriver driver;

	     // Constructor
	     public LoginChase(WebDriver driver) {
	         this.driver = driver;
	         PageFactory.initElements(driver, this); 
	     }

	     // Locators
	     @FindBy(id = "userId-text-input-field")
	     WebElement email;

	     @FindBy(id = "password-text-input-field")
	     WebElement password;

	     @FindBy(id = "signin-button") 
	     WebElement loginbtn;

	     // Action Method
	     public void login_EasyCal(String uname, String pass) {
	         email.sendKeys(uname);
	         password.sendKeys(pass);
	         loginbtn.click();
	     }
}