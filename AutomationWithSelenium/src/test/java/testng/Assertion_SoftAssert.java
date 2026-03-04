package testng;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion_SoftAssert {
	
	@Test
	public void method1()
	{
		System.out.println("Method 1 starts");
		
		String a = "Pune";
		String b = "Mumbai";
		
		String c = "Goa";
		String d = "hydrabad";
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(a, b);
		soft.assertEquals(c, d);
		soft.assertAll();
		
		System.out.println("Method 1 complete");
	}

}
