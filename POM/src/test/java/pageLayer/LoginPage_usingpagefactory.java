package pageLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_usingpagefactory {
	
	WebDriver driver;
	public LoginPage_usingpagefactory(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locate the element
	@FindBy(id="email")
	WebElement email;
	
	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(id = "submit")
	WebElement submit;
	
	//create method
	//create method for email
	public void enteremail(String emailID)
	{
		email.sendKeys(emailID);
		System.out.println("entered email");
		
	}
	public void enterpassword()
	{
		password.sendKeys("entered password");
		System.out.println("entered email");
	}
	public void clicksubmit()
	{
		submit.click();
		System.out.println("Clicked on Submit button");
	}

}
