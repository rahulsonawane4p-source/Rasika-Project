package testLayer;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

import pageLayer.LoginPage;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//connect the driver to actual browser
		System.setProperty("WebDriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		//upcasting
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//pass the URL
		driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
		System.out.println("open the URL");
		Thread.sleep(3000);
		
		//create the object of LoginPage from pageLayer package
		LoginPage login = new LoginPage(driver);
		System.out.println("create the object of LoginPage from pageLayer package");
		Thread.sleep(3000);
		
		//now we have to enter the email, pass, and click on submit button by using LoginPage reference veriable or LoginPage instance
		login.enterEmail("Rasika2@gmail.com");
		System.out.println("Entered Email");
		Thread.sleep(3000);
		
		login.enterpassword("Rasika123");
		System.out.println("Entered Password");
		Thread.sleep(3000);
		
		login.clickonsubmitbutton();
		System.out.println("Click on submit button");
		Thread.sleep(3000);
		
		System.out.println("Execution Successful");
		Thread.sleep(3000);
		
		driver.close();

	}

}
