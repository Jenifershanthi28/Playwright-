package org.flipkart.stepdefinition;



import org.flipkart.resources.Commonactions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends Commonactions{
	Commonactions c=new Commonactions();
	@Before
	public void beforeScenario() {
		c.launching();
		System.out.println("Method has begun");
	}
	
	@After
	public void AfterScenario() {
		
		System.out.println("Method has end");
//		driver.quit();
	}
	

}
