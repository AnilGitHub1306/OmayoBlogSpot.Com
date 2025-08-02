package test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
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

public class UploadFileByRobotClass {

	@Test
	public void downloadFile() throws InterruptedException, Throwable {

		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.get("https://demoqa.com/upload-download");
		
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		
		
		WebElement choosefilebutton = driver.findElement(By.id("uploadFile"));
		js.executeScript("arguments[0].scrollIntoView();", choosefilebutton);
		System.out.println("selenium focus on choosefilebutton");
		js.executeScript("arguments[0].click();", choosefilebutton);
		
		System.out.println("Clicked choosefilebutton");
		
		Thread.sleep(5000);
		
		Robot rb = new Robot();
		rb.delay(2000);
		
		StringSelection filePath = new StringSelection("C:\\fakepath\\sampleFile (3).jpeg");

		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
		System.out.println("File Copied");
		rb.delay(2000);
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		System.out.println("Press Control+V");
	
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		System.out.println("Released Control+V");
		rb.delay(2000);
		
		rb.keyRelease(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		System.out.println("enter done");
		rb.delay(2000);
		
		WebElement feedback = driver.findElement(By.xpath("//p[@id='uploadedFilePath']"));
		 if(feedback.isDisplayed()==true)
		 {System.out.println("Tc is pass");}
		 else
		 {System.out.println("Tc is failed");}
	}
	
	}
