package Basicweb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MethodsofWebDriverInterface {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Enter URL
		driver.get("https://www.google.com/");
		
		//get title of google page and print it on console
		String title = driver.getTitle();
		System.out.println("the title of the page is :"+ title);
		
		//get URL of google page and print it on console
		String currentUrl = driver.getCurrentUrl();
		System.out.println("the URL of the page is :"+ currentUrl);
		
		//Get the source code of google page and print on console
		String PageSource = driver.getPageSource();
		System.out.println("source code of google page is :"+ PageSource);
		
		//Halt the program execution for 2 seconds
		Thread.sleep(2000);
		
		//close the browser
		driver.close();
		
	}

}
