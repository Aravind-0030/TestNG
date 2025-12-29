package org.practiceOne;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojo.DemoQaPojo;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.utils.HelperClass;

public class QaDemo extends HelperClass {
  @BeforeClass
  public void browseropn() {
	  
	  browserLaunch();
	  maxWindow();
	  impliWait();
  }
  
  @Test(priority=1)
  private void demoqaLaunch() {
	
	  launchUrl("https://demoqa.com/register");
}
  @Test(priority=2)
  private void demoqaRegister() throws IOException {
	
	  DemoQaPojo dp = new DemoQaPojo();
	  
	  WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  WebElement frstname = dp.getFrstname();
	  WebElement lstname = dp.getLstname();
	  WebElement user = dp.getUser();
	  WebElement pass = dp.getPass();
	  WebElement robot = dp.getRobot();
	  WebElement regbutton = dp.getRegbutton();
	  
	  String firstnamedata = getData("C:\\Users\\aravi\\eclipse-workspace\\TestngProject\\src\\test\\resources\\testdatas\\Qaregister.xlsx", "Sheet1", 1, 1);
	  String lastnamedata = getData("C:\\Users\\aravi\\eclipse-workspace\\TestngProject\\src\\test\\resources\\testdatas\\Qaregister.xlsx", "Sheet1", 4, 2);
	  String userdata = getData("C:\\Users\\aravi\\eclipse-workspace\\TestngProject\\src\\test\\resources\\testdatas\\Qaregister.xlsx", "Sheet1", 1, 3);
	  String passdata = getData("C:\\Users\\aravi\\eclipse-workspace\\TestngProject\\src\\test\\resources\\testdatas\\Qaregister.xlsx", "Sheet1", 3, 4);
	  
	  sendInput(frstname, firstnamedata);
	  Assert.assertEquals("Aravind", frstname.getAttribute("Value"));
	  System.out.println(firstnamedata);
	  
	  sendInput(lstname, lastnamedata);
	  Assert.assertEquals("L", lstname.getAttribute("Value"));
	  System.out.println(lastnamedata);
	  
	  sendInput(user, userdata);
	  Assert.assertTrue(userdata.startsWith("Ar"));
	  System.out.println(userdata);
	  
	  sendInput(pass, passdata);
	  System.out.println(passdata);
	  
	  WebElement outer = driver.findElement(By.xpath("//iframe[contains(@src,'form')]"));
	  driver.switchTo().frame(outer);
	  
	  WebElement inner = driver.findElement(By.xpath("//iframe[@title='reCAPTCHA'][@role='presentation']"));
	  driver.switchTo().frame(inner);
	  btnClick(robot);
	  
	  driver.switchTo().defaultContent();
	 
	  btnClick(regbutton);
}
  @AfterClass
  private void webPageClose() {
	
	  browserClose();
}
  
}
