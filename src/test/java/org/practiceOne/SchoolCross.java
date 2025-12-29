package org.practiceOne;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SchoolCross {
	
	public static WebDriver driver;
	
	@Parameters("browser")
	@Test
	private void crossTest(String br) {
		
		if(br.startsWith("ch")) {
			
			driver = new ChromeDriver();
		}
		else if (br.contains("g")) {
			
			driver = new EdgeDriver();
			
		}
		else {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/");
		

	}

}
