package testng;

import org.testng.annotations.Test;

public class Grouping_Concept_2 {
	
	@Test(groups = {"Sanity"})
	public void a()
	{
		System.out.println("Test case 1");
	}
	

	@Test(groups = {"Sanity" , "Regression"})
	public void b()
	{
		System.out.println("Test case 2");
	}
	

	@Test(groups = {"Sanity" , "Smoke"})
	public void c()
	{
		System.out.println("Test case 3");
	}
	

	@Test(groups = {"Regression"})
	public void d()
	{
		System.out.println("Test case 4");
	}
	

	@Test(groups = {"Smoke"})
	public void e()
	{
		System.out.println("Test case 5");
	}
	

	@Test(groups = {"Smoke" , "Regression"})
	public void f()
	{
		System.out.println("Test case 6");
	}
	

	@Test(groups = {"Regression" , "Sanity"})
	public void g()
	{
		System.out.println("Test case 7");
	}
	

	@Test(groups = {"Sanity"})
	public void h()
	{
		System.out.println("Test case 8");
	}
	

	@Test(groups = {"Regression"})
	public void i()
	{
		System.out.println("Test case 9");
	}
	
	@Test(groups = {"Regression" , "Sanity"})
	public void j()
	{
		System.out.println("Test case 10");
	}
	
	@Test(groups = {"Regression" , "Sanity"})
	public void k()
	{
		System.out.println("Test case 11");
	}
	
	@Test(groups = {"Regression"})
	public void l()
	{
		System.out.println("Test case 12");
	}
	
	@Test(groups = {"Sanity"})
	public void m()
	{
		System.out.println("Test case 13");
	}
	
	@Test(groups = {"Smoke"})
	public void n()
	{
		System.out.println("Test case 14");
	}
	
	@Test(groups = {"Smoke" , "Sanity"})
	public void o()
	{
		System.out.println("Test case 15");
	}
	
	@Test(groups = {"Regression" , "Smoke"})
	public void p()
	{
		System.out.println("Test case 16");
	}
	
	









}
