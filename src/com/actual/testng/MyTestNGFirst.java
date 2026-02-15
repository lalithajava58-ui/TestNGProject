package com.actual.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MyTestNGFirst {
	 WebDriver driver;
	@BeforeClass
    public void setUp() {
        // Code that will be invoked when this test is instantiated, before any test method runs
        System.out.println("BeforeClass method executed");
        
        driver = new ChromeDriver();
       driver.get("https://www.techlistic.com/2020/06/automate-ecommerce-website.html");
    }

    @AfterClass
    public void tearDown() {
        // Code that will be invoked after all test methods in this class have run
        System.out.println("AfterClass method executed");
    }
@Test
public void home() throws InterruptedException {
	
	Thread.sleep(5000);
	driver.findElement(By.xpath(" WebDriver driver")).click();
}
   

   
}
