//locate the webElements and create methods for it

package pageLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		
		PageFactory.initElements(driver,this);
	}
	
	//locate the elements
	@FindBy(id="email")
	WebElement email;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="submit")
	WebElement submitbutton;
	
	//create methods
	public void enterEmail(String emailID)
	{
		email.sendKeys(emailID);
		System.out.println("enter email");
	}
	
	public void enterPassword(String pass)
	{
		password.sendKeys(pass);
		System.out.println("enter password");
	}
	
	public void clickonsubmit()
	{
		submitbutton.click();
		System.out.println("enter on submit button");
	}

}


