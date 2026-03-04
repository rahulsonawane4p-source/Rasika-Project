package takes_screenshot;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShot1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		//launch the browser
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//pass the url
		driver.get("https://www.facebook.com/r.php/");
		Thread.sleep(2000);
		
		//maximize the window 
		driver.manage().window().maximize();
		
		//locate the name field by using id locator
		WebElement name = driver.findElement(By.xpath("//input[@name='firstname']"));
		name.sendKeys("Rasika");
		Thread.sleep(2000);
		
		//locate the Surname field by using name locator
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Sonawane");
		Thread.sleep(2000);
		
		//handle the day dropdown by using .selectbyindex(); method
		//locate the day dropdown
		WebElement day = driver.findElement(By.xpath("//select[@name='birthday_day']"));
		
		//create the object of select class
		Select sel = new Select(day);
		sel.selectByIndex(20);
		Thread.sleep(2000);
		
		//handle the month dropdown by using .selectbyvalue(); method
				//locate the day dropdown
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		
		//create the object of select class
		Select sel1 = new Select(month);
		sel1.selectByValue("5");
		Thread.sleep(2000);
		
		//handle the year dropdown by using .selectbyvisibletext(); method
		//locate the day dropdown
		WebElement year = driver.findElement(By.xpath("//select[@name='birthday_year']"));
		
		//create the object of select class
		Select sel2 = new Select(year);
		sel2.selectByVisibleText("1999");
		
		Thread.sleep(2000);
		//locate the female gender field
		WebElement gender = driver.findElement(By.xpath("//input[@value='1']"));
		gender.click();
		Thread.sleep(2000);
		
		//click on signup button
		//locate the signup button
		WebElement button = driver.findElement(By.xpath("//button[@class='_6j mvm _6wk _6wl _58mi _3ma _6o _6v']"));
		button.click();
		Thread.sleep(2000);
		
		//takes screenshot
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		//create object of simple date format and provide format
		DateFormat dateformat = new SimpleDateFormat("dd-mm-yyyy h-m-s");
		
		//to fetch current date and time
		Date date = new Date();
		String pagename = "facebookpage";
		
		//provide the destination path
		File dest = new File("C:\\Users\\rahul\\eclipse-workspace\\AutomationWithSelenium\\target\\"+pagename +dateformat.format(date)+".png");
		FileUtils.copyFile(src, dest);
		
		System.out.println("Execution Successful");
		driver.close();

	}

}
