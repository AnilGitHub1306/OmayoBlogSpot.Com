package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import test.BaseClassTest;

public class util  {
	static WebDriver driver;
	public static void captureScreenshot(WebDriver driver,String name) throws IOException
	{
		   
			TakesScreenshot ts =(TakesScreenshot)driver;
			File sourceFile= ts.getScreenshotAs(OutputType.FILE);
			File destFile = new File(System.getProperty("user.dir")+"//screenshot."+name+".jpg");
			
			FileHandler.copy(sourceFile, destFile);
		
			
	}

}
