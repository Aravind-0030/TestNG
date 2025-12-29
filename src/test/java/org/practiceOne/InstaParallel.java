package org.practiceOne;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class InstaParallel {

public static WebDriver driver;
	@Test
	private void instatc_01() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("aravind.lak2011@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Arav@0511");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
	//	driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.quit();

	}
	
	@Test
	private void instatc_02() {
		
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']")).sendKeys("aravind.lak2011@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Arav@0511");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.quit();

	}
	
	@Test
	private void instatc_03() {
		
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.instagram.com/");
		
		driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']")).sendKeys("aravind.lak2011@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Arav@0511");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.quit();
	}
}
