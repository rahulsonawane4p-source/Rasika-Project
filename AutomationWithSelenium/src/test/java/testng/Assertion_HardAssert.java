package testng;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_HardAssert {
	
	//if both Strings are Different then it should not execute full code till "System.out.println("Test 1 Method is Completed");" 
	//it should stop execution where it found strings are different and move to next test case or next method
	@Test
	public void ab() 
	{
		String a = "Pune"; //Actual Result
		String b = "Malegaon"; //Expected Result
		Assert.assertEquals(a,b); //Hard Assert Syntax
		System.out.println("Test 1 Method is Completed");
	}
	
	//if both Strings are same then it should execute full code till "System.out.println("Test 3 Method is Completed");"
	@Test
	public void cd() 
	{
		String c = "Mumbai"; //Actual Result
		String d = "Goa"; //Expected Result
		Assert.assertEquals(c,d,"Strings not Matched"); //we can give error statement in Syntax/code
		System.out.println("Test 2 Method is Completed");
	}
	
	//if both Strings are same then it should execute full code till "System.out.println("Test 3 Method is Completed");"
	@Test
	public void ef() 
	{
		String e = "Delhi"; //Actual Result
		String f = "Delhi"; //Expected Result
		Assert.assertEquals(e, f);
		System.out.println("Test 3 Method is Completed");
	}

}
