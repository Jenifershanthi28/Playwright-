package org.naukri.stepdefinition;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ElectronisSteps {
	public static Playwright playwright;
	public static Browser browser;
	public static Page page;
	private String Enter;

@Given("user launches the browser")
public void user_launches_the_browser() {
	
	playwright = Playwright.create();
	browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false) );
	page = browser.newPage();
	page.navigate("https://freelance-learn-automation.vercel.app/login");
	System.out.println("Title of the page is :" + page.title());
	
	Locator search=page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email"));
	search.fill("jeni294@gmail.com");
	
	Locator password=page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password"));
	password.fill("1234567");
	page.locator(".submit-btn").click();
}

@Given("user handles popup")
public void user_handles_popup() {
	
	
}

@When("user selects electronic")
public void user_selects_electronic() {
	
}

@When("user selects earphones")
public void user_selects_earphones() {
}

@Then("user adds the product into cart")
public void user_adds_the_product_into_cart() {
}
}
