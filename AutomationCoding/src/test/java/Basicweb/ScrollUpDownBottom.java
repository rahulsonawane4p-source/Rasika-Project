package Basicweb;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUpDownBottom {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		//1)Scenario 1: To scroll down the web page by pixel.
		
		 // Launch the application		
        driver.get("http://demo.guru99.com/test/guru99home/");
        driver.manage().window().maximize();
        
     // This  will scroll down the page by  1000 pixel vertical
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("window.scrollBy(0,1000)");
        
        //2)Scenario 2: To scroll down the web page by the visibility of the element.
     // Launch the application		
        driver.get("http://demo.guru99.com/test/guru99home/");
        driver.manage().window().maximize();
     
     //Find element by link text and store in variable "Element"        		
        WebElement Element = driver.findElement(By.linkText("Linux"));

        //This will scroll the page till the element is found	
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("arguments[0].scrollIntoView();", Element);
        
        //3)Scenario 3: To scroll down the web page at the bottom of the page.
        // Launch the application		
        driver.get("http://demo.guru99.com/test/guru99home/");
        driver.manage().window().maximize();
     
        //This will scroll the web page till end.	
        
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        JavascriptExecutor js2 = (JavascriptExecutor) driver;
        
        //4)Scenario 4: Horizontal scroll on the web page
        // Launch the application		
        driver.get("http://demo.guru99.com/test/guru99home/");
        driver.manage().window().maximize();
     
        WebElement Element1 = driver.findElement(By.linkText("VBScript"));
        
        //This will scroll the page Horizontally till the element is found	
        JavascriptExecutor js3 = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", Element1);

        
        
	
	}

}
