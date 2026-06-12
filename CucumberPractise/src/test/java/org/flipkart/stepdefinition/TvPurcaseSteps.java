package org.flipkart.stepdefinition;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.flipkart.objectrepository.TvPurcasePage;
import org.flipkart.resources.Commonactions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TvPurcaseSteps extends Commonactions{
	
	Commonactions c=new Commonactions();
	TvPurcasePage t=new TvPurcasePage();


	@Given("user launching browser")
	public void user_launching_browser() throws InterruptedException {
		Thread.sleep(2000);
		t.getLaunchingBrowser().click();
//		WebElement elememnt=driver.findElement(By.xpath("//span[contains(@class,'b3wTlE')]"));
//		elememnt.click();
	}

	@When("user search realme mobile")
	public void user_search_realme_mobile() {
		t.getSearch().sendKeys("realme tv");
		t.getSearch().sendKeys(Keys.ENTER);
//		WebElement element=driver.findElement(By.className("q"));
//		element.sendKeys("realme tv");
//		  element.sendKeys(Keys.ENTER);
	}

	@When("user handling window")
	public void user_handling_window() {
		WebElement element=driver.findElement(By.xpath("//img[@class='UCc1lI'][1]"));
		 element.click();
	}

	@Then("user getting the text of the mobile")
	public void user_getting_the_text_of_the_mobile() {
		c.windowsHandling();
		WebElement element=driver.findElement(By.partialLinkText("realme TechLife 109 cm "));
		System.out.println("Name:" + (element.getText()));
	}
	@When("user search  <samsung tv>")
	public void user_search_samsung_tv() {
		t.getSearch().sendKeys("realme tv");
		t.getSearch().sendKeys(Keys.ENTER);
//		WebElement element=driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
//		element.sendKeys("Samsung tv");
//		  element.sendKeys(Keys.ENTER);	
	}

	@Then("user take screenshot")
	public void user_take_screenshot() throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("C:\\Users\\HP\\eclipse-workspace_backup\\CucumberPractise\\target\\screenshot.png");
		FileUtils.copyFile(src, target);
	}



}
