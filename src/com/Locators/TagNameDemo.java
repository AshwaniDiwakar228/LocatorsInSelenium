package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TagNameDemo {

		WebDriver driver;
		int Total=0;
		
		@BeforeTest
		public void setup() {
			System.setProperty("webdriver.chrome.driver","C:\\SeleniumCompleteProgram\\Locators in Selenium\\Chrome Browser Driver\\chromedriver.exe");
			driver=new ChromeDriver();
			driver.manage().window().maximize();
		}
		@Test
		public void LinkTest() throws Exception {
			driver.navigate().to("https://www.hollandandbarrett.com/");
			Thread.sleep(5000);
			driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]")).click();
			driver.findElement(By.linkText("Vitamins & Supplements")).click();
			
			List<WebElement> links=driver.findElements(By.tagName("a"));
			System.out.println(links.size());
			
			for(WebElement ele: links) {
				System.out.println(ele.isDisplayed());
				System.out.println(ele.isEnabled());
				System.out.println(ele.getAttribute("href"));
			}
			
			WebElement ele=links.get(3);
			ele.click();
		}
		@AfterTest
		public void teardown() {
			driver.quit();
		}
		

	}
