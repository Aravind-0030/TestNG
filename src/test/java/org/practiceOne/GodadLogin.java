package org.practiceOne;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GodadLogin {
	
	WebDriver driver;
  
  @BeforeClass
  public void browserOpen() {
	  
	  driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	 }
  
  @Test(priority=1)
  private void godadtc_01() {
	
	  driver.get("https://sso.godaddy.com/");
	  
	 

}
  @Test(priority=2)
  private void godadtc_02() throws InterruptedException {
	  
	  WebElement username = driver.findElement(By.id("username"));
	  username.sendKeys("aravind.lak2011@gmail.com");
	  
	  Assert.assertEquals("aravind.lak2011@gmail.com", username.getAttribute("Value"));
	  
	  WebElement password = driver.findElement(By.id("password"));
	  password.sendKeys("Aravind@1993");
	  
	  Assert.assertEquals("Aravind@1993", password.getAttribute("Value"));
	  
	  driver.findElement(By.id("remember-me")).click();
	  
	  driver.findElement(By.id("submitBtn")).click();
	  
	  Thread.sleep(3000);
	

}
  @BeforeMethod
  private void startTime() {
	
	  Date d = new Date();
	  System.out.println(d);
}
  
  @AfterMethod
  private void endTime() {
	
	  Date d = new Date();
	  System.out.println(d);

}
  
  @AfterClass
  private void webpageClose() {
	
	  driver.quit();

}
  
  
}
