package waits;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;

public class Implicit_Wait {

	public static void main(String[] args) {
		
		System.setProperty("WebDriver.Chrome.driver", "C:\\\\Users\\\\rahul\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://accounts.google.com/lifecycle/steps/signup/name?continue=https://mail.google.com/mail/e-11-136cd1f6677984b3dd525f9eaf9ce4-7633d3c71848993d63c63ca9b88337c2e5ab5bd8&dsh=S1527048469:1753680293095614&flowEntry=SignUp&flowName=GlifWebSignIn&service=mail&TL=ALgCv6zD0HU7F-w6VftyKF6hn4mBcPp_e_ZdW4fZ4U3nv7kq4t_U2DVaDGZoHnCg");
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//locate the element
		driver.findElement(By.name("firstName")).sendKeys("Rasika");
		
		driver.findElement(By.name("lastName")).sendKeys("Sonawane");
		
		driver.findElement(By.xpath("//span[@class='VfPpkd-vQzf8d']")).click();
		
		System.out.print("Execution Successful");
		
		driver.close();

	}

}
