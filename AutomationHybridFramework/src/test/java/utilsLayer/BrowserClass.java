//launch the browser	

package utilsLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BrowserClass {
	
	public static WebDriver startApplication(WebDriver driver , String browsername , String URL) 
	{
		if(browsername.equals("chrome"))
		{
			System.setProperty("WebDriver.chrome.driver", "C:\\Users\\rahul\\eclipse-workspace\\AutomationHybridFramework\\Driver\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		
		else if(browsername.equals("FireFox"))
		{
			System.setProperty("WebDriver.gecko.driver", "enter firefox driver path");
			driver = new FirefoxDriver();
		}
		
		else if (browsername.equals("IE"))
		{
			System.setProperty("WebDriver.ie.driver", "enter IE driver path");
			driver = new InternetExplorerDriver();
		}
		
		else
		{
			System.out.println("Does not support this browser");
		}
		
		//maximize the window
		driver.manage().window().maximize();
		
		//add implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//pass the url
		driver.get(URL);
		
		return driver;
			
	}
	
	public static void quitBrowser(WebDriver driver) throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	}

}
