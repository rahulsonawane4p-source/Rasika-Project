package testng;

import org.testng.annotations.Test;

public class Grouping_Concept_1 {
		
		@Test(groups= {"Sanity"})
		public void TestCase1()
		{
			System.out.println("It's Sanity TastCase1 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Sanity"})
		public void TestCase2()
		{
			System.out.println("It's Sanity TastCase2 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Sanity"})
		public void TestCase3()
		{
			System.out.println("It's Sanity TastCase3 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Regression"})
		public void TestCase4()
		{
			System.out.println("It's Regression TastCase4 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Regression"})
		public void TestCase5()
		{
			System.out.println("It's Regression TastCase5 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Regression"})
		public void TestCase6()
		{
			System.out.println("It's Regression TastCase6 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Retesting"})
		public void TestCase7()
		{
			System.out.println("It's Retesting TastCase7 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Retesting"})
		public void TestCase8()
		{
			System.out.println("It's Retesting TastCase8 from Grouping_Concept_1 class");
		}
		
		@Test(groups= {"Retesting"})
		public void TestCase9()
		{
			System.out.println("It's Retesting TastCase9 from Grouping_Concept_1 class");
		}

	}

