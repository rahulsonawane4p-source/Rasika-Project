package handling_dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_Count {

	public static void main(String[] args) {
		
		//launch the browser
		System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 
		 //pass the url
		 driver.get("https://www.facebook.com/r.php/");
		 
		 //maximize the screen
		 driver.manage().window().maximize();
		 
		 //locate the day dropdown
		 WebElement la = driver.findElement(By.xpath("//select[@id='day']"));
		 
		 //create the object of select class
		 Select sel = new Select(la);
		 
		 //print the dropdown list
		 List<WebElement> ab = sel.getOptions();
		 
		 //print the values present in dropdown
		int a= ab.size();
		System.out.println(a);
		
		 //locate the month dropdown
		////create the object of select class
		//print the dropdown list
		
		driver.close();

	}

}
