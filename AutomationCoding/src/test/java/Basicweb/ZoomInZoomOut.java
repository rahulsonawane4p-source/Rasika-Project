package Basicweb;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		// navigate to a webpage 
		driver.get("https://demo.guru99.com/V4/"); 
		driver.manage().window().maximize();
		 
		// set the zoom level to 50% 
		//if u want to zoom out decrease the % value and if u want to zoom in then increase the % value
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("document.body.style.zoom='50%'"); 

	}

}
