package org.practiceOne;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Rerun {
	
	public static WebDriver driver;
	
	@Test(retryAnalyzer = FailedRerun.class)
	private void fbtc_01() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");

	}
	
	@Test
	private void fbtc_02() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		String title = driver.getTitle();
		
		Assert.assertTrue(title.startsWith("Face"));

	}
	
	@Test
	private void tc_03() {
		
		Assert.assertTrue(false);

	}

}
