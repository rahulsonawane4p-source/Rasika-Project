package navigation_interface;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class Naviagato_To_Back_Forword_Refresh {

	public static void main(String[] args) throws InterruptedException {
		
				//1. Open a browser
		System.setProperty("WebDriver.Chrome.Driver","C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
				//2. Pass the URL
		driver.get("https://www.facebook.com/login.php/");
		
		Thread.sleep(3000);
		
				//3. Capture the title of the page
		String Title = driver.getTitle();
		
				//4. Navigate to another URL
		driver.navigate().to("https://www.youtube.com/");
		System.out.println("Title of the page is = "+Title);
		
		Thread.sleep(3000);
		
				//5. Capture the title of the page
		String Title1 = driver.getTitle();
		System.out.println("Title of the page is = "+Title1);
		
				//6. Navigate back to previous page
		driver.navigate().back();
		
		Thread.sleep(3000);
		
				//7. Capture the title of the page
		String Title2 = driver.getTitle();
		System.out.println("Title of the page is = "+Title2);
		
				//8. Refresh the page
		driver.navigate().refresh();
		
				//9. navigate forward
		driver.navigate().forward();
		
		Thread.sleep(3000);
		
				//10. capture the title of the page
		String Title3 = driver.getTitle();
		System.out.println("Title of the page is = "+Title3);
		
				//11. Refresh the page
		driver.navigate().refresh();
		
		Thread.sleep(3000);
		
		System.out.println("Execution Successfull");

	}

}
