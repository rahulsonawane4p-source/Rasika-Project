package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	//create object repository without page factory
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	
	{
		this.driver = driver;
	}
	
	//locate the elements from webpage
	By email = By.id("email");
	By password = By.id("password");
	By submitbutton = By.id("submit");
	
	//create non static method
	//method to enter email id
	public void enterEmail(String emailID)
	{
		driver.findElement(email).sendKeys(emailID);
	}
	
	//create method to enter password
	public void enterpassword(String pass)
	{
		driver.findElement(password).sendKeys(pass);
	}
	
	//create the method for submit button
	public void clickonsubmitbutton()
	{
		driver.findElement(submitbutton).click();
	}
}
