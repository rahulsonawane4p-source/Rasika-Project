package static_table;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;

public class Static_table {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		
		//Table count
		List <WebElement> ls = driver.findElements(By.tagName("table"));
		int a = ls.size();
		System.out.println("Table Count = "+a);
		
		for(WebElement tablecount: ls)
		{
			String a1 = tablecount.getText();
			System.out.println("table"+a1);
		}
		Thread.sleep(2000);
		
		System.out.println("------------------------------------------------------------------------------------");
		
		//table row count
		List<WebElement> row = driver.findElements(By.tagName("tr"));
		int r = row.size();
		System.out.println("Row Count = "+r);
		
		for(WebElement rowall : row)
		{
			String RowPrint = rowall.getText();
			System.out.println("Print Row Value = "+RowPrint);
		}
		Thread.sleep(2000);
		
		System.out.println("------------------------------------------------------------------------------------");
		
		//table head count
		List<WebElement> head = driver.findElements(By.tagName("th"));
		int h = head.size();
		System.out.println("Table heading count = "+h);
		
		for(WebElement heading : head) 
		{
			String HeadingPrint = heading.getText();
			System.out.println("Print Table heading value = "+HeadingPrint);
		}
		Thread.sleep(2000);
		
		System.out.println("------------------------------------------------------------------------------------");
		//table data count
		List<WebElement> data = driver.findElements(By.tagName("td"));
		int d = data.size();
		System.out.println("Count of data present in Table = "+d);
		
		for(WebElement data1 : data)
		{
			String Data2 = data1.getText();
			System.out.println("Print table data = "+Data2);
		}
		Thread.sleep(2000);
		
		System.out.println("Execution Successful");
		driver.close();
		

	}

}
