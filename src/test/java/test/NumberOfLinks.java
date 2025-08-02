package test;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NumberOfLinks {

	@Test
	public void downloadFile() {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.get("https://demoqa.com/links");
		
	    List<WebElement> links = driver.findElements(By.xpath("//a"));
	    int nooflinks = links.size(); 
	    System.out.println(nooflinks);
	    for (WebElement pagelink : links)
	         {
	    	 String link = pagelink.getAttribute("href"); 
	         System.out.println(link);
	    	}

		
		driver.quit();
	}
}
