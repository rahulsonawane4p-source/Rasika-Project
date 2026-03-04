package handle_multiple_tabs;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class Multiple_Tabs {

	public static void main(String[] args) throws InterruptedException {
		
		//Connecting driver with actual browser
		//upcasting
		//passing the properties frome webdriver to browser class
		//pass the URL
		//click on Orange HRM link
		//move back to main window and pass First Name, Last Name
		//click on Visit Facebook
		//back to Orange HRM site and pass the user name and password
		//back to main site and pass the address
		//move to facebook login page and click on Create new account or enter email and password
		//come to main window
		//close the browser
		
		//Connecting driver with actual browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");			
		
		//upcasting
		//passing the properties frome webdriver to browser class
		WebDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//pass the URL
		driver.get("file:///C:/Users/rahul/Downloads/Multiple_Tabs.html");
		System.out.println("parent window is open");
		Thread.sleep(3000);
		
		//get the handle of window by using getwindowHandle() method
		String parent = driver.getWindowHandle();
		System.out.println("Get handle of Basic Details site");
		
		//enter first name
		driver.findElement(By.xpath("//input[@name='fname']")).sendKeys("Rasika");
		System.out.println("First name entered as = Rasika");
		Thread.sleep(3000);
		
		//click on Orange HRM link
		driver.findElement(By.linkText("Orange HRM")).click();
		System.out.println("Clicked on OrangeHRM link");
		Thread.sleep(3000);
		
		//get the handle of Orange HRM window
		Set<String> Child_1 = driver.getWindowHandles();
		System.out.println("Get handle of OrangeHRM site");
		
		//we cannot use set properties because it's not usefull for us so we are converting set into list/arraylist so we can use List properties to handle multiple windows
		ArrayList<String> list = new ArrayList<String>(Child_1 );
		
		//move back to main window and pass Last Name
		driver.switchTo().window(list.get(0));
		System.out.println("Switched to main window");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='lname']")).sendKeys("Sonawane");
		System.out.println("Last name entered as = Sonawane");
		Thread.sleep(3000);
		
		//click on Visit Facebook
		driver.findElement(By.linkText("Visit Facebook")).click();
		Thread.sleep(3000);
		
		//Get the handle of Facebook site
		Set<String> Child_2 = driver.getWindowHandles();
		System.out.println("Get handle of Facebook site");
		
		//convert set into list to use list properties
		ArrayList<String> list1 = new ArrayList<String>(Child_2);
		
		//back to Orange HRM site and pass the user name and password
		driver.switchTo().window(list1.get(1));
		System.out.println("Switched to Orange HRM site");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		System.out.println("Passed the user name as = Admin");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		System.out.println("Passed the Password as = admin123");
		Thread.sleep(3000);
		
		//back to main site and pass the address
		driver.switchTo().window(list1.get(0));
		System.out.println("Switched to main window");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='address']")).sendKeys("Pune");
		System.out.println("Address passed as = Pune");
		Thread.sleep(3000);
		
		//move to facebook login page and enter email and Click on login button
		driver.switchTo().window(list1.get(2));
		System.out.println("Switched to Facebook site");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("6598911");
		System.out.println("Email passed as = 6598911");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@name='login']")).click();
		System.out.println("Clicked on Login Button");
		Thread.sleep(3000);
		
		//come to main window
		driver.switchTo().window(list1.get(0));
		System.out.println("Switched to Main Window");
		Thread.sleep(3000);
		
		System.out.println("Execution Successful");
		
		//close the browser
		driver.quit();

	}

}