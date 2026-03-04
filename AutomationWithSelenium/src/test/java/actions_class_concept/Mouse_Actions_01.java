package actions_class_concept;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Actions_01 {

	public static void main(String[] args) throws InterruptedException {
		
		//connecting browser with driver
		System.setProperty("WebDriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//pass the URL
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Thread.sleep(1000);
		
		//locate the webElement
		WebElement DoubleClick = driver.findElement(By.xpath("//*[text()='Double-Click Me To See Alert']"));
		Thread.sleep(1000);
		
		//create the object of actions class using webdriver instance
		Actions act = new Actions(driver);
		
		//double click on method by using
		act.doubleClick(DoubleClick).build().perform();
		Thread.sleep(1000);
		
		System.out.println("Successfully double click webelement");
		
		//handle alert
		//switch focus from main window to alert window
		Alert a = driver.switchTo().alert();
		Thread.sleep(1000);
		
		//capture the text from alert 
		String s = a.getText();
		System.out.println("Alert text is = "+s);
		Thread.sleep(1000);
		
		//click on ok using accept() method from alert class
		a.accept();
		Thread.sleep(1000);
		
		//pass the second url for draganddrop
		driver.navigate().to("https://demo.guru99.com/test/drag_drop.html");
		Thread.sleep(1000);
		
		//locate the webelement to drag
		WebElement drag = driver.findElement(By.xpath("//li[@class='block14 ui-draggable']"));
		Thread.sleep(1000);
		
		//locate the WebElement to drop
		WebElement drop = driver.findElement(By.xpath("//ol[@class='field14 ui-droppable ui-sortable']"));
		Thread.sleep(1000);
		
		act.dragAndDrop(drag, drop).build().perform();
		Thread.sleep(1000);
		
		//locate the webelement to drag
		WebElement drag1 = driver.findElement(By.linkText("5000"));
		Thread.sleep(1000);
		
		//locate the WebElement to drop
		WebElement drop1 = driver.findElement(By.xpath("//ol[@id='amt7']"));
		Thread.sleep(1000);
		
		act.dragAndDrop(drag1, drop1).build().perform();
		Thread.sleep(1000);		
		System.out.println("Draganddrop successfully done");
		
		
		driver.navigate().back();
		Thread.sleep(1000);
		
		//pass the third url
		driver.navigate().to("https://ui.vision/demo/webtest/dragdrop/");
		Thread.sleep(1000);
		
		//locate the element to click and hold
		WebElement one = driver.findElement(By.linkText("one"));
		act.clickAndHold(one).build().perform();
		System.out.println("successfully Click and hold the webelement");
		Thread.sleep(1000);
		
		WebElement two = driver.findElement(By.linkText("two"));
		WebElement bin = driver.findElement(By.xpath("//div[@id='bin']"));
		act.clickAndHold(two).release(bin).build().perform();
		Thread.sleep(3000);
		System.out.println("Successfully realease an element");
		
		driver.navigate().back();
		System.out.println("Execution Successfull");
		driver.close();
		
	}

}
