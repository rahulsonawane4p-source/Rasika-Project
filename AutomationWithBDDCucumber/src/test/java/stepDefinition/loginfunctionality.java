package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginfunctionality {

	WebDriver driver;
	@Given(": User is on login page")
	public void user_is_on_login_page() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
		driver.manage().window().maximize();
	}

	@When(": User enters UserName")
	public void user_enters_user_name() {
		
	driver.findElement(By.id("email")).sendKeys("rasika@gmail.com");
	System.out.println("Entered User name");
	
	}

	@When(": User Enters Password")
	public void user_enters_password() {
		
		driver.findElement(By.id("password")).sendKeys("Rasika@123");
		System.out.println("Entered Password");
	}

	@Then(": User click on Submit button")
	public void user_click_on_submit_button() {
		
		driver.findElement(By.id("submit")).click();
		System.out.println("Click on Submit Button");
		
	}

	@Then(": user is Verifying the title of the page")
	public void user_is_verifying_the_title_of_the_page() {
		
		String PageTitle = driver.getTitle();
		System.out.println("WebPage Title = "+PageTitle);
	}

	@Then(": Close the Session")
	public void close_the_session() {
		driver.close();
	}


}
