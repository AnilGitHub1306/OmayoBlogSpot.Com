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

public class DownloadFileCrome {

	@Test
	public void downloadFile() {

		String downloadPath = "C:\\Users\\Anil\\Downloads";

		// Create a map to store preferences
		HashMap<String, Object> prefs = new HashMap<>();
        // Set the default download directory path
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false); // Disable download prompt
		
        // Pass the prefs map into ChromeOptions
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		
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
		
		WebElement downloadButton=driver.findElement(By.xpath("//a[@id='downloadButton']"));
		executor.executeScript("arguments[0].click();", downloadButton);
		
		File file =new File ("C:\\Users\\Anil\\Downloads\\sampleFile (3).jpeg");
		
		boolean value=file.exists();
		Assert.assertTrue(value, "File not found");
		
		driver.quit();
	}
}
