//passing the inputs and values

package testLayer;

import org.testng.annotations.Test;

import baseLayer.BaseClass;
import pageLayer.LoginPage;

public class LoginTest extends BaseClass{
	
	@Test
	public void loginpageinputs()
	{
		LoginPage login = new LoginPage(driver);
		
		//enter email
		login.enterEmail("rasikas@gmail.com");
		
		//enter password
		login.enterPassword("rasika@123");
		
		//click on submit button
		login.clickonsubmit();
		
	}

}
