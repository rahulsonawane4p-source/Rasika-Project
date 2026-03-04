package handle_frame;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Frame {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		//switch the focus to 1st frame
		driver.switchTo().frame(0);
		System.out.println("Switch focus to 1st frame");
		Thread.sleep(2000);
		
		//locate the text box
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Frame 1");
		System.out.println("Frame_1");
		Thread.sleep(2000);
		
		//switch focus to main frame
		driver.switchTo().defaultContent();
		System.out.println("Switch the focus to main frame");
		
		//switch focus to 2nd frame
		driver.switchTo().frame(1);
		System.out.println("Switch the focus to 2nd frame");
		
		//locate the textbox from frame 2nd
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Frame 2");
		System.out.println("Frame_2");
		Thread.sleep(2000);
		
		//switch the focus to main frame
		driver.switchTo().defaultContent();
		System.out.println("Switch the focus to main frame");
		
		//switch the focus to 3rd frame
		driver.switchTo().frame(2);
		System.out.println("Switch the focus to 3rd frame");
		
		//locate the textbox under frame and send the value
		driver.findElement(By.name("mytext3")).sendKeys("Frame 3");
		System.out.println("Frame_3");
		Thread.sleep(2000);
		
		//switch the focus to main frame
		driver.switchTo().defaultContent();
		System.out.println("Switch the focus to main frame");
		
		//switch the focus to 4rd frame 
		driver.switchTo().frame(3);
		System.out.println("Switch the focus to 4th frame");
		
		//locate the textbox and send the value
		driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("Frame 4");
		System.out.println("Frame_4");
		Thread.sleep(2000);
		
		//switch the focus to main frame
		driver.switchTo().defaultContent();
		System.out.println("Switch the focus to main frame");
		
		//switch the focus to 5th frame
		driver.switchTo().frame(4);
		System.out.println("Switch the focus to 5th frame");
		
		//locate the textbox and send the value
		driver.findElement(By.name("mytext5")).sendKeys("Frame 5");
		System.out.println("Frame_5");
		Thread.sleep(2000);
		
		System.out.println("Execution Successfull");
		//driver.close();
		

	}

}
