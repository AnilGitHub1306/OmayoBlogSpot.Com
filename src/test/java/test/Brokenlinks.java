package test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Brokenlinks {

	@Test
	public void downloadFile() throws IOException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.get("http://www.deadlinkcity.com/");
		
	    List<WebElement> links = driver.findElements(By.xpath("//a"));
	    
	    
	    
	    
	    int noOfLinks = links.size(); 
	    System.out.println("Total number of links present: "+noOfLinks);
	    for (WebElement pagelink : links)
	         {
	    	 String linkString = pagelink.getAttribute("href"); 
	    	 
	    	 if(linkString==null ||linkString.isEmpty()) {
	    		 System.out.println("Links is empty or  null");
	    	 }
	    	 else
	    	 {
	    		 URL url = new URL(linkString);
	    		HttpURLConnection con= (HttpURLConnection)url.openConnection();
	    		con.connect();
	    		
	    		if(con.getResponseCode()>=400)
	    		{
	    			System.out.println("link is broken");
	    		}
	    		
	    		else {
	    			System.out.println("link is not broken: "+linkString);
	    		}
	    	 }
	    	}

		
		driver.quit();
		
		
		   WebElement link = driver.findElement(By.xpath("//a"));
		
		
		   Actions act= new Actions(driver);
		
		act.dragAndDropBy(link, 300, 500).perform();
		
		
		
		
	}
}
