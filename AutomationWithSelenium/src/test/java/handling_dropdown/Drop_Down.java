package handling_dropdown;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_Down {

	public static void main(String[] args) throws InterruptedException {
		
		//Lauching the browser
		System.setProperty("WebDriver.chrome.driver","C:\\Users\\rahul\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Passing the URL
		driver.get("https://www.facebook.com/r.php/");
		
		//Maximize the screen
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		//Locate the day dropdown
		WebElement Day = driver.findElement(By.xpath("//Select[@id='day']"));
		
		
		//Create the object of select class for day dropdown
		Select sel = new Select(Day);
		
		
		//Select the value from dropdown by using selectbyvisibletext() method
		sel.selectByVisibleText("21");
		System.out.println("Day get selected as 21");
		
		Thread.sleep(3000);
		
		//verify it selected current option is currect or not from day Dropdown
		WebElement day1 = sel.getFirstSelectedOption();
		String day2 = day1.getText();
		System.out.println("Verify Day Value"+day2);
		
		Thread.sleep(3000);
		
		//locate the month dropdown
		WebElement Month = driver.findElement(By.xpath("//select[@id='month']"));
		
		//Create the object of select class for month dropdown
		Select sel1 = new Select(Month);
		
		//Select the option from month dropdown by using .selectbyvalue(); method
		sel1.selectByValue("5");
		System.out.println("May month is get selected");
		
		//verify it selected current option is currect or not from month Dropdown
		WebElement Selectedmonth = sel1.getFirstSelectedOption();
		String Month1 = Selectedmonth.getText();
		System.out.println("Verify month value = "+Month1);
		
		
		Thread.sleep(3000);
		
		//locate the year dropdown
		WebElement Year = driver.findElement(By.xpath("//select[@id='year']"));
		
		//Create the object of Select class for year dropdown
		Select sel2 = new Select(Year);
		
		//select the value from dropdown by using .selectbyindex(); method
		sel2.selectByIndex(26);
		System.out.println("Year is selected as 1999");
		
		//verify it selected current option is currect or not from year Dropdown
		WebElement SelectedYear = sel2.getFirstSelectedOption();
		String Year_Value = SelectedYear.getText();
		System.out.println("Verify Year Value = "+Year_Value);
		
		System.out.println("Execution Sccessfull");
		
		driver.close();
		

	}

}
