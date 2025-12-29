package org.practiceOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FaceData {
	
	public static WebDriver driver;
	
	@Test(dataProvider = "fblogin")
	private void fbLogin(String username,String password) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		}
	
	@DataProvider(name = "fblogin",indices = {0,3})
	
	public  Object[][] getData() {
		
		return new Object[][] {
			
			{"aravind.lak2011@gmail.com","Arav@123"},
			{"priya0511@gmail.com","Priya123"},
			{"Hema345@gmail.com","Hema345"},
			{"lathab123@yahoo.com","latha123"},
			
			};

	}
	

}
