package waits;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Impicit_Explicit_Wait {

	public static void main(String[] args) {
		
		//connecting driver with actual browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		//Upcasting
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//pass the url
		driver.get("https://www.amazon.in/");
		
		//apply explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='desktop-grid-1']")));
		element.click();
		
		System.out.println("Execution Successful");
		driver.close();

	}

}
