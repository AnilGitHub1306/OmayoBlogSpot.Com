package test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Zoom {
	@Test
	public void zoom() throws AWTException  {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
	
		try {
			driver.get("http://www.deadlinkcity.com/");
			
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			Thread.sleep(5);
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//Method 1	
	//	Actions act =new Actions(driver);
	//	act.keyDown(Keys.CONTROL).keyDown(Keys.ADD).keyDown(Keys.ADD).keyDown(Keys.ADD).perform();
		
	//Method 2
		
//		Robot b = new Robot();
//		b.keyPress(KeyEvent.VK_CONTROL);
//		b.keyPress(KeyEvent.VK_ADD);
//		
//		b.keyRelease(KeyEvent.VK_CONTROL);
//		b.keyRelease(KeyEvent.VK_ADD);
		
		
	//Method 3
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom='200%'");
		
	}
}
