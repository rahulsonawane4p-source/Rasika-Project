package task1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class RegistrationPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//launch the browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//maximize the screen
		driver.manage().window().maximize();
		
		//pass the URL
		driver.get("https://demo.opencart.com/en-gb?route=account/register");
		
		Thread.sleep(3000);
		
		//locate the elements
		driver.findElement(By.name("firstname")).sendKeys("Rasika");
		Thread.sleep(3000);
		
		driver.findElement(By.id("input-lastname")).sendKeys("Sonawane");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("rasikasonawane73@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.className("//input[@type='password']")).sendKeys("Rasika@123");
		Thread.sleep(3000);
		
		driver.close();	

	}

}
