package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations {
	
	/*TestNG Annotations sequence
	@BeforeSuite
	@BeforeTest
	@BeforeClass
	@BeforeMethod
	@Test
	@AfterMethod
	@AfterClass
	@AfterTest
	@AfterSuite*/
	
	@BeforeSuite
	public void a()
	{
		System.out.println("Method A");
	}
	
	@BeforeTest
	public void c()
	{
		System.out.println("Method C");
	}
	
	@BeforeClass
	public void b()
	{
		System.out.println("Method B");
	}
	
	@BeforeMethod
	public void d()
	{
		System.out.println("Method D");
	}
	
	@Test
	public void f()
	{
		System.out.println("Method F");
	}
	
	@AfterMethod
	public void g()
	{
		System.out.println("Method G");
	}
	
	@AfterClass
	public void i()
	{
		System.out.println("Method I");
	}
	
	@AfterTest
	public void e()
	{
		System.out.println("Method E");
	}
	
	@AfterSuite
	public void h()
	{
		System.out.println("Method H");
	}

}
