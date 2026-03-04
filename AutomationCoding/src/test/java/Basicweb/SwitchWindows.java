package Basicweb;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchWindows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		        // we are using chrome driver
		        System.setProperty("webdriver.chrome.driver", "Path of chromedriver.exe");
		        WebDriver driver = new ChromeDriver();

		        // entering the URL
		        driver.get("https:// www.geeksforgeeks.org/");

		        // to maximize the window
		        driver.manage().window().maximize();

		        // to delete all cookies
		        driver.manage().deleteAllCookies();

		        // to Scroll the screen to locate element
		        JavascriptExecutor je = (JavascriptExecutor)driver;
		        je.executeScript("window.scrollBy(0, 200)");
		        driver.findElement(By.xpath("(// span[text()='Courses at GeeksforGeeks'])[2]")).click();

		        // to select a particular course
		        Thread.sleep(2000);
		        driver.findElement(By.xpath("(// h4[text()='Data Structures and Algorithms - Self Paced'])[1]")).click();

		        // it will open with new tab

		        // to click on (Read more here) on new window
		        driver.findElement(By.xpath("(// a[text()='(Read more here)'])[1]")).click();

		        // statement to understand that operation is performed on new window
		        System.out.println("operation is performed on new window");
		    }
	}


