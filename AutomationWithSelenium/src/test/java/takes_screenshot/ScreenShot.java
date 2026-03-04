package takes_screenshot;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class ScreenShot {

	public static void main(String[] args) throws IOException {
		
		//launch the browser
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		//here we did upcasting
		WebDriver driver = new ChromeDriver();
		
		//pass the url
		driver.get("https://www.google.com/");
		
		//maximize the window
		driver.manage().window().maximize();
		
		//how takes screenshot
		//here we did downcasting
		//property of downcasting = we can only perform downcasting when upcasting the done previously on code
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//File is a class
		//we have to accesse File class from Java package
		//getScreenshotAs this is mathod comes under TakesScreenshot interface 
		//getScreenshotAs() in this mathod we have to pass the argument OutputType.FILE compulsary while we  are taking the screenshot
		File scr = ts.getScreenshotAs(OutputType.FILE);
		
		//FileUtil is a class comes under this org.apache.commons.io.FileUtils package 
		//destination file address should be the address of target file and at the last we have to give the file name with extenstion like Google_page.png this
		FileUtils.copyFile(scr, new File("C:\\Users\\rahul\\eclipse-workspace\\AutomationWithSelenium\\target\\Google_page.png"));
		System.out.println("Screnshot get Successfully");
		
		System.out.println("Execution Successful");
		driver.close();

	}

}
