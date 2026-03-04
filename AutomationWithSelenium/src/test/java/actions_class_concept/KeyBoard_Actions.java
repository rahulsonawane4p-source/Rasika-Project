package actions_class_concept;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;

public class KeyBoard_Actions {

	public static void main(String[] args) throws InterruptedException {
		
		//connecting the browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//maximize the screen
		driver.manage().window().maximize();
		
		//pass the url
		driver.get("https://demo.automationtesting.in/Register.html");
		
		//create the object of actions class by using webdriver instance
		Actions act = new Actions(driver);
		
		//locate the first name webelement
		WebElement first_name = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		act.click(first_name);
		act.keyDown(Keys.SHIFT).sendKeys("r").keyUp(Keys.SHIFT).sendKeys("asika").build().perform();	
		System.out.println("First name is entered as = Rasika");
		Thread.sleep(2000);
		
		//locate the last name webelement
		act.sendKeys(Keys.TAB);
		WebElement last_name = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		act.keyDown(Keys.SHIFT).sendKeys("s").keyUp(Keys.SHIFT).sendKeys("onawane").build().perform();
		System.out.println("Last name is entered as = Sonawane");
		Thread.sleep(2000);
		
		//locate the Address webelement
		WebElement address = driver.findElement(By.xpath("//textarea[@ng-model='Adress']"));
		act.click(address);
		act.keyDown(Keys.SHIFT).sendKeys("p").keyUp(Keys.SHIFT).sendKeys("une").build().perform();
		System.out.println("Address is entered as = Pune");
		Thread.sleep(2000);
		
		//locate the email address field
		WebElement email = driver.findElement(By.xpath("//input[@ng-model='EmailAdress']"));
		act.click(first_name);
		//copy the first name from first name box
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();
		act.click(email);
		//paste the copied first name
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).sendKeys("s@gmail.com").build().perform();
		System.out.println("email is entered as = rasikas@gmail.com");
		Thread.sleep(2000);
		
		System.out.println("Execution successful");
		driver.close();

	}

}
