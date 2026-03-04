package stepDefinition;

import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class datadriventesting {
	WebDriver driver;
	
	@Given("User is on login page")
	
	public void user_is_on_login_page() throws InterruptedException {
		
		System.setProperty("WebDriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://thinking-tester-contact-list.herokuapp.com/login");
	    Thread.sleep(3000);
	}

	@When("user is providing {string} & {string}")
	public void user_is_providing(String UserName, String Password) throws InterruptedException {
		
		driver.findElement(By.id("email")).sendKeys(UserName);
		driver.findElement(By.id("password")).sendKeys(Password);
	    Thread.sleep(3000);
	}

	@Then("User click on Submit button")
	public void user_click_on_submit_button() throws InterruptedException {
		driver.findElement(By.id("submit")).click();
		Thread.sleep(3000);
	    
	}

	@Then("Verifying the title of the page")
	public void verifying_the_title_of_the_page() throws InterruptedException {
		
	    String a = driver.getTitle();
	    System.out.println("Title of the page is = "+a);
	    Thread.sleep(3000);
	}
	
	

}
