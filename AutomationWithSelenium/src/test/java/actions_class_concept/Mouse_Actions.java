package actions_class_concept;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Actions {

	public static void main(String[] args) throws InterruptedException {
		
		//connecting driver and browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//pass the url
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		//locate the webelement
		WebElement link = driver.findElement(By.linkText("Fashion"));
		//create the Actions class object
		Actions act = new Actions(driver);
		//use mouse action ".MoveToElement();" mehtod
		act.moveToElement(link).build().perform();
		Thread.sleep(3000);
		//pass the 2nd url
		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
		//locate the webelement for rightclick
		WebElement right_click = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		//Right click on element by using .contextclick(); method
		act.contextClick(right_click).build().perform();
		Thread.sleep(2000);
		//locate the element to click on
		WebElement copy = driver.findElement(By.xpath("//*[text()='Copy']"));
		//click on element by using .click(); method
		act.click(copy).build().perform();
		Thread.sleep(2000);
		//handle alert
		Alert a = driver.switchTo().alert();
		a.accept();
		System.out.println("Execution Successful");
		driver.close();
	}

}
