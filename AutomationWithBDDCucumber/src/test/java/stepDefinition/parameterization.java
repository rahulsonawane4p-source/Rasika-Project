package stepDefinition;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class parameterization {
	
	WebDriver driver;
	@Given("User is on Demo Form page")
	public void user_is_on_demo_form_page() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver" , "C:\\Users\\rahul\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demo.guru99.com/test/newtours/register.php");
	    Thread.sleep(3000);
	}

	@When("user is Verifying the title of the page")
	public void user_is_verifying_the_title_of_the_page() {
		String a = driver.getTitle();
		System.out.println("Title of the page is = "+a);
	    
	}

	@Then("User enters the personal INFO")
	public void user_enters_the_personal_info(DataTable dataTable) throws InterruptedException {
		

		List <List <String>> data = dataTable.cells();
		
		driver.findElement(By.name("firstName")).sendKeys(data.get(0).get(1));
		driver.findElement(By.name("lastName")).sendKeys(data.get(1).get(1));
		driver.findElement(By.name("phone")).sendKeys(data.get(2).get(1));
		driver.findElement(By.name("userName")).sendKeys(data.get(3).get(1));
	   
		Thread.sleep(3000);
	}

	@Then("Close the Session")
	public void close_the_session() {
		
		driver.close();
	    
	}


}
