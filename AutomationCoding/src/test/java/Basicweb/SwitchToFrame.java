package Basicweb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SwitchToFrame {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//navigates to the Browser
	    driver.get("https://demo.guru99.com/test/guru99home/"); 
	    driver.manage().window().maximize();
	    
	    //switching the frame by ID
	    driver.switchTo().frame("a077aa5e");
	    System.out.println("We are switch to the frame");
	    
	    //Clicks the iframe
	    driver.findElement(By.xpath("html/body/a/img")).click();	    
	    System.out.println("We are done");
	    
	   
	       
	   


	}

}
