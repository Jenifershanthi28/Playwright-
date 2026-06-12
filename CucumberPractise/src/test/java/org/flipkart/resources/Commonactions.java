package org.flipkart.resources;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Commonactions {
	public static WebDriver driver;
	
	public void launching() {
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("start maximized");
		
		
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
	}
	
	public void popup() throws InterruptedException {

		Thread.sleep(3000);
				
		driver.findElement(By.xpath("//span[contains(@class,'b3wTlE')]")).click();
		
	}
	public void windowsHandling() {
		String parent=driver.getWindowHandle();
		for (String win : driver.getWindowHandles()) {
		    driver.switchTo().window(win);
		}
	}
	public void screenshot() throws IOException {
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\HP\\eclipse-workspace_backup\\CucumberPractise\\target\\Screenshots.png");
		FileUtils.copyFile(src, target);
	}
	

}
