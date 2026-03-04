package dimension;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

		public class Dimension_Demo {

			public static void main(String[] args) throws InterruptedException {
				
				//connecting driver to browser
				System.setProperty("WebDriver.Chrome.driver", "C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				WebDriver driver = new ChromeDriver();
				
				//pass the URL
				driver.get("https://chatgpt.com/");
				System.out.println("URL passed");
				Thread.sleep(3000);
				
				//maximize the window
				driver.manage().window().maximize();
				System.out.println("maximize window");
				Thread.sleep(3000);
				
				//set the dimension by using dimension class
				//create the object of dimension class by passing resolution instance
				Dimension d = new Dimension(300,500);
				driver.manage().window().setSize(d);
				System.out.println("dimesion passed as (300,500)");
				Thread.sleep(3000);
				
				//print height and width of window
				int H = d.getHeight();
				int W = d.getWidth();
				System.out.println("Height of the window is = "+H +"Width of the window is = "+W);
				Thread.sleep(3000);
				
				//used fullscreen() method
				driver.manage().window().fullscreen();
				System.out.println("fullscreen() method passed");
				Thread.sleep(3000);
				
				//minimize the window
				driver.manage().window().minimize();
				System.out.println("window minimize");
				Thread.sleep(3000);
				
				//maximize the window again
				driver.manage().window().maximize();
				System.out.println("window Maximize again");
				Thread.sleep(3000);
				
				System.out.println("Execution Sccessfull");
				driver.close();
		
			}

		}

