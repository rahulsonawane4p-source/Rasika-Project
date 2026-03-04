package testRunner;

import org.junit.runner.RunWith;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)

@CucumberOptions(
		
		features = {"datadriventesting1.feature"},
		
		glue = {"datadriventesting1.java"} ,
		
		dryRun = false,
		
		monochrome = true
		
		)

public class TestRunner {

}
