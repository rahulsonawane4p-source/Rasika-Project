package handle_multiple_tabs;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class GetWindowHandle_Handles {

	public static void main(String[] args) {
		
		//connecting driver with actual server
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		//upcasting
		//accessing the properties of webdriver into class
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//pass the URL
		driver.get("https://www.geeksforgeeks.org/");
		
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String window = driver.getWindowHandle();
		System.out.println("parent window address = "+window);
		
		//locate the webelement so we can click on it and move to next tab
		driver.findElement(By.linkText("Full Stack Live Classes")).click();
		
		Set<String> multiplewindow = driver.getWindowHandles();
		System.out.println("Child window address = "+multiplewindow);
		
		//number of window opened on browser at the same time
		int number = multiplewindow.size();
		System.out.println("Total window open on browser = "+number);
		
		System.out.println("Execution Successful");
		driver.close();
		
		

	}

}
