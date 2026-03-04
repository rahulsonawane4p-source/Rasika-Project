package alert_handle;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Dismiss_Alert {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		System.setProperty("WebDriver.Chrome.Driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//pass the URL
		driver.get("https://letcode.in/alert");
		
		//maximize the screen
		driver.manage().window().maximize();
		
		//locate the confirm alert button
		WebElement CB = driver.findElement(By.id("confirm"));
		Thread.sleep(3000);
		
		//Click on confirm alert button
		CB.click();
		
		//switch focus to alert
		Alert a = driver.switchTo().alert();
		Thread.sleep(3000);
		
		//capture the text present on alert for verification
		String text = a.getText();
		if(text.equals("Are you happy with LetCode?")) {
			System.out.println("Test case is passed");
		}
		else
		{
			System.out.println("Test case is failed");

		}
		System.out.println("Text present on alert = "+text);
		
		Thread.sleep(3000);
		//used dismiss method to click on cancel button
		a.dismiss();
		System.out.println("successfully click on dismiss button");
		
		System.out.println("Execution Successful");
		Thread.sleep(3000);

		//Close the window
		driver.close();
		
	}

}
