package testng;

import org.testng.annotations.Test;

public class TestNG_Enabled {
	
	@Test
	public void a()
	{
		System.out.println("Method A ");
	}
	//we use "enabled = false" to skip any test case
	@Test(enabled = false)
	public void b()
	{
		System.out.println("Method B ");
	}
	@Test
	public void c()
	{
		System.out.println("Method C ");
	}
	@Test
	public void d()
	{
		System.out.println("Method D ");
	}
	@Test(enabled = false)
	public void e()
	{
		System.out.println("Method E");
	}
	

}
