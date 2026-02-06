package test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class ParallelTestDemo extends BaseTest 
{
	 @Test(description = "Google Search Test")
	 public void googleSearchTest() 
	 {
		 WebDriver driver = threadDriver.get(); //Obtain WebDriver from ThreadLocal variable
		 
		 driver.get("https://www.google.co.in/");
	  
		 //driver.findElement(By.name("q")).sendKeys("Hello World", Keys.ENTER);
	  
		 System.out.println("Thread ID: " + Thread.currentThread().getId() + " - " +  driver.getTitle());
	 }
	 
	 @Test(description = "Yahoo Search Test")
	 public void yahooSearchTest() 
	 {
		 WebDriver driver = threadDriver.get(); //Obtain WebDriver from ThreadLocal variable
		 
		 driver.get("https://in.search.yahoo.com/");
	  
		//driver.findElement(By.name("p")).sendKeys("Hello World", Keys.ENTER);
	  
		 System.out.println("Thread ID: " + Thread.currentThread().getId() + " - " +  driver.getTitle());
	 }
}
