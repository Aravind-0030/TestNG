package org.practiceOne;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SpotifyGroup {
	
	public static WebDriver driver;
	
	@Test(groups = "smoke")
	private void arrHit() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("(//span[text()='Show all'])[2]")).click();
		driver.findElement(By.xpath("(//span[@class='CardTitle__LineClamp-sc-1h38un4-0 RBShQ']/span)[2]")).click();
		
		Thread.sleep(3000);
		driver.quit();
		

	}
	
	@Test(groups = "sanity")
	private void aniHit() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("(//span[text()='Show all'])[2]")).click();
		driver.findElement(By.xpath("//span[text()='Anirudh Ravichander']")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}
	
	@Test(groups = "regression")
	private void singhHit() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("(//span[text()='Show all'])[2]")).click();
		driver.findElement(By.xpath("//span[text()='Arijit Singh']")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}
	
	@Test(groups = {"smoke","sanity"})
	private void dhaNew() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("//span[text()='Aawaara Angaara']")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}
	
	@Test(groups = "regression,sanity")
	private void rajaHit() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("//span[text()='Aashiqui 2']")).click();
		
		Thread.sleep(3000);
		driver.quit();
		

	}
	
	

}
