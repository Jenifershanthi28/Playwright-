package org.runner;
import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;




	@RunWith(Cucumber.class) 
	
	@CucumberOptions (features= { "src/test/resources/Feature/TvPurcase.feature",
		    "src/test/resources/Feature/MobilePurchase.feature"} ,
	                  
			         glue = "org.flipkart.stepdefinition" ,
			         
			plugin = {"pretty", "html:target/report.html"} ,
			 
			monochrome = true ,
			
			dryRun = false)
	public class TestRunnerClass {	

}
