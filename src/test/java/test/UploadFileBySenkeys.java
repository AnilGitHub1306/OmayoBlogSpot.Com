package test;

import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UploadFileBySenkeys {

	@Test
	public void downloadFile() {

		String downloadPath = "C:\\Users\\Anil\\Downloads";

        
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.get("https://demoqa.com/");
		
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		
		WebElement elementButton=driver.findElement(By.xpath("(//div[@class='card-up'])[1]"));
		executor.executeScript("arguments[0].scrollIntoView();", elementButton);
		executor.executeScript("arguments[0].click();", elementButton);
		
		WebElement uploadAndDownloadButton=driver.findElement(By.xpath("//span[text()='Upload and Download']"));
		executor.executeScript("arguments[0].scrollIntoView();", uploadAndDownloadButton);
		executor.executeScript("arguments[0].click();", uploadAndDownloadButton);
		
		WebElement uploadButton=driver.findElement(By.xpath("//input[@id='uploadFile']"));
		uploadButton.sendKeys("C:\\Users\\Anil\\Downloads\\sampleFile (3).jpeg");
		
		WebElement uploadedFilePath=driver.findElement(By.xpath("//p[@id='uploadedFilePath']"));
		
		String actualUploadedFilePathFeedback = uploadedFilePath.getText();
		String expectedUploadedFilePathFeedback="C:\\fakepath\\sampleFile (3).jpeg";
		
		Assert.assertEquals(actualUploadedFilePathFeedback, expectedUploadedFilePathFeedback);
		
		driver.quit();
	}
}
