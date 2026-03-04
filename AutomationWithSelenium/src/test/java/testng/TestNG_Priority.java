package testng;

import org.testng.annotations.Test;

public class TestNG_Priority {
	
	//ideally in TestNG it execute program in alphabetical order when the priorities is not given 
	//the alphabetical order is done by method name
	//we can give priority by using -ve , +ve  integer numbers and also 0
	
	@Test(priority = 4)
	public void a()
	{
		System.out.println("Method A");
	}
	
	@Test(priority = -1)
	public void b()
	{
		System.out.println("Method B");
	}
	
	@Test(priority = 0)
	public void c()
	{
		System.out.println("Method C");
	}
	
	@Test(priority = -3)
	public void d()
	{
		System.out.println("Method D");
	}
	
	@Test(priority = 1)
	public void e()
	{
		System.out.println("Method E");
	}
	
	//When the priority is not given it automatically consider 0
	@Test()
	public void f()
	{
		System.out.println("Method F");
	}

}
