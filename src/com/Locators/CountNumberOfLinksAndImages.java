package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CountNumberOfLinksAndImages {
	WebDriver driver;
	@BeforeTest
	   public void  Setup() {
		System.setProperty("webdriver.chrome.driver","C:\\SeleniumCompleteProgram\\Locators in Selenium\\Chrome Browser Driver\\chromedriver.exe");//key value pair
	     driver = new ChromeDriver();
		driver.manage().window().maximize();
}
	@Test
	public void findElementById() throws Exception{
		driver.navigate().to("https://www.naukri.com/");
		
		
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		for(WebElement ele:allLinks) {
			System.out.println(ele.getText());
			System.out.println(ele.getAttribute("href"));
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			}
		List<WebElement> allImages=driver.findElements(By.tagName("img"));
		System.out.println("Total images on this page" + allImages.size());
		for(WebElement ele:allImages) {
			System.out.println("src" + ele.getAttribute("src"));
		}
	}
		
	@AfterTest
	public void teardown() {
			driver.quit();
	}
	

}
