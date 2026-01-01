package com.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Locators {
	@Test
	public void IDLocator() {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompleteProgram\\Locators in Selenium\\Chrome Browser Driver\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
         driver.get("https://practicetestautomation.com/practice-test-login/");
         driver.manage().window().maximize();
         
         driver.findElement(By.id("username")).sendKeys("student");
         driver.findElement(By.name("password")).sendKeys("Password123");
         //driver.findElement(By.xpath("/html/body/div/div/section/section/div[1]/button")).click();
         driver.findElement(By.xpath("//button[@id='submit']")).click();
         driver.quit();
	}

}
