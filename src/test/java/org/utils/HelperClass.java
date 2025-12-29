package org.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HelperClass {
	
	public static WebDriver driver;
	
	public static void browserLaunch() {
		
		driver = new ChromeDriver();

	}
	
	public static void maxWindow() {
		
		driver.manage().window().maximize();

	}
	public static void impliWait() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public static void browserClose() {
		
		driver.quit();
	}
	
	public static void sendInput(WebElement element, String text) {
		
		element.sendKeys(text);
		
	}
	
	public static void btnClick(WebElement element) {
		
		element.click();

	}
	public static void launchUrl(String url) {
		
		driver.get(url);

	}
	
	public static String getData(String filename,String sheetname,int rownum,int cellnum) throws IOException {
		
		FileInputStream file = new FileInputStream(filename);
		XSSFWorkbook wbook = new XSSFWorkbook(file);
		XSSFSheet sheet = wbook.getSheet(sheetname);
		XSSFRow row = sheet.getRow(rownum);
		XSSFCell cell = row.getCell(cellnum);
		
		DataFormatter data = new DataFormatter();
		String datas = data.formatCellValue(cell);
		
		return datas;
		

	}

}
