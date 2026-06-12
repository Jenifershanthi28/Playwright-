package org.flipkart.objectrepository;

import org.flipkart.resources.Commonactions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TvPurcasePage extends Commonactions {

	public TvPurcasePage () {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getLaunchingBrowser() {
		return launchingBrowser;
	}

	public WebElement getSearch() {
		return Search;
	}

	@FindBy  ( xpath = "//span[contains(@class,'b3wTlE')]")
	private WebElement launchingBrowser;
	
	@FindBy  ( xpath = "(//input[@title='Search for Products, Brands and More'])[1])")
	private WebElement Search;
	
	
	
}
