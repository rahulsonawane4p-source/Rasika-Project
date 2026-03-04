//passing the URL and close the browser

package baseLayer;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import utilsLayer.BrowserClass;

public class BaseClass {
	
	public WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = BrowserClass.startApplication(driver, "chrome", "https://thinking-tester-contact-list.herokuapp.com/login");
		
		System.out.println("Application started");
		System.out.println("BEFORE-CLASS Method");
	}
	
	@AfterClass
	public void teardownsession() throws InterruptedException
	{
		System.out.println("After-Class method");
		System.out.println("Closing the Browser");
		
		BrowserClass.quitBrowser(driver);
	}

}
