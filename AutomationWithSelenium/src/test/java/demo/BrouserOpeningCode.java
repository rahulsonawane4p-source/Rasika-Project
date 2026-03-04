package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrouserOpeningCode {

	public static void main(String[] args) {
		
		//Lunch the Browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		// Pass the URL
		driver.get("https://www.facebook.com/login.php/");
		System.out.println("URl Successfully passed");
		
		//Capture the title of the page
		String gt = driver.getTitle();
		System.out.println("Title of the page = "+gt);
		
		//Capture the current URL
		String gcu = driver.getCurrentUrl();
		System.out.println("Current URL of the page = "+gcu);
		
		//Close the Current Window
		driver.close();

	}

}
