package org.flipkart.stepdefinition;

import java.io.IOException;
import java.util.List;

import org.flipkart.objectrepository.TvPurcasePage;
import org.flipkart.resources.Commonactions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MobilePurchaseSteps extends Commonactions {
	
	Commonactions c=new Commonactions();
	TvPurcasePage t=new TvPurcasePage();
	
	@Given("user launches browser")
	public void user_launches_browser() {
		c.launching();
	}

	@Given("user handles popup")
	public void user_handles_popup() throws InterruptedException {
	   c.popup();
	}

	@When("user searches nokia mobile")
	public void user_searches_nokia_mobile() {
      t.getSearch().sendKeys("Nokia mobile");
      t.getSearch().sendKeys(Keys.ENTER);
		
	}

	@When("user chooses mobile")
	public void user_chooses_mobile() {
		driver.findElement(By.partialLinkText("Nokia 105 Classic Single")).click();
		WebElement ele=driver.findElement(By.xpath("//html/body/div/div/div[3]/div/div[2]/div[2]/div/div/div/a/div[3]/div[1]/div/span"));
		System.out.println(ele.getText());
	}

	@Then("user handles window")
	public void user_handles_window() {
	    c.windowsHandling();
	}

	@Then("user takes screenshot")
	public void user_takes_screenshot() throws IOException {
		c.screenshot();
	}

	@When("user searches <mobiles>")
	public void user_searches_mobiles(io.cucumber.datatable.DataTable dataTable) {
		List<String> asList = dataTable.asList();
		WebElement element = t.getSearch();
		element.sendKeys(asList.get(0));
		element.sendKeys(Keys.ENTER);
		WebElement text=driver.findElement(By.xpath("//li[text()='256 GB ROM']/ancestor::div[1]"));
		System.out.println(text.getText());
	}

	@Then("user handles windows")
	public void user_handles_windows() {
		
		t.windowsHandling();
		
		
	}

}
