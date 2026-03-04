package alert_handle;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Accept_Alert {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//pass the url
		driver.get("https://letcode.in/alert");
		
		//maximize the screen
		driver.manage().window().maximize();
		
		//locate the button
		WebElement button = driver.findElement(By.xpath("//button[@id='accept']"));
		
		//click the button
		button.click();
				
		Thread.sleep(3000);
		
		//Switch from main window to alert window
		Alert a = driver.switchTo().alert();
		
		Thread.sleep(3000);
		
		//capture the text on alert
		String text = a.getText();
		if(text.contains("Welcome")) {
			System.out.println("Test case is successfull");
		}
		else
		{
			System.out.println("Test case is fail");
		}
		System.out.println(text);
		
		//Click on ok button
		a.accept();
		
		System.out.println("Execution Successfull");
		driver.close();
		
	}

}
