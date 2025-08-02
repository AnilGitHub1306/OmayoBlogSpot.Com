package test;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassTest {
	
	public static WebDriver driver=null;
	Logger log =Logger.getLogger("OmayoBlogSpot.Com");
	@BeforeClass
	public void setUp()
	{
		
		PropertyConfigurator.configure("log4j.properties");
	//	WebDriverManager.chromedriver().setup();
	//	driver= new ChromeDriver();
		
	}

}
