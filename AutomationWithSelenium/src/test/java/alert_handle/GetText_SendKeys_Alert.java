package alert_handle;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class GetText_SendKeys_Alert {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		System.setProperty("WebDriver.Chrome.Driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//pass the url
		driver.get("https://letcode.in/alert");
		
		//maximize the window
		driver.manage().window().maximize();
		
		//locate the prompt alert button
		WebElement pb = driver.findElement(By.xpath("//button[@class='button is-primary']"));
		
		//click on prompt alert button
		pb.click();
		Thread.sleep(3000);
		
		//Switch focus to alert
		Alert a = driver.switchTo().alert();
		Thread.sleep(3000);
		
		String text = a.getText();
		System.out.println("Capture the text on alert = "+text);
		a.sendKeys("Rasika");
		System.out.println("Enter the name as rasika");
		Thread.sleep(3000);
		a.accept();
		
		System.out.println("Execution Successful");
		driver.close();

	}

}
