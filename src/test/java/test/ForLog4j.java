package test;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@org.testng.annotations.Listeners(test.Listeners.class)
public class ForLog4j extends BaseClassTest {
	
	Logger lgr =Logger.getLogger("OmayoBlogSpot.Com");
	
	@BeforeClass
	public void t1()
	{PropertyConfigurator.configure("log4j.properties");}
	
	@Test(priority=1)
	public void registration() {
	//	PropertyConfigurator.configure("log4j.properties");
		lgr.info("registration");}
		
	
	@Test(priority=2)
	public void logIn() {
	//	PropertyConfigurator.configure("log4j.properties");
	lgr.info("logIn");
	
	}
	
	@Test(priority=3)
	public void search() {
	//	PropertyConfigurator.configure("log4j.properties");
	lgr.info("search");
		
	}
	
	@Test(priority=5)
	public void addToCart() {
	//	PropertyConfigurator.configure("log4j.properties");
		SoftAssert as = new SoftAssert();
		as.assertTrue(true);
		as.assertAll();
		lgr.info("addToCart");
		
	}
	
	@Test (priority=4)
	public void logOut() {
	//	PropertyConfigurator.configure("log4j.properties");
		lgr.info("logOut");
		
	}
}
