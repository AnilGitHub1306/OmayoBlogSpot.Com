package test;

import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import jdk.internal.org.jline.utils.Log;

@org.testng.annotations.Listeners(test.Listeners.class)
public class ListenersUsesInMethods extends BaseClassTest {
	

	@Test(priority=1)
	public void registration() {
	//	Log.info("registration");
		Reporter.log("registration");
	}
	
	@Test(priority=2)
	public void logIn() {
	//	Log.info("logIn");
	Reporter.log("logIn");
	}
	
	@Test(priority=3)
	public void search() {
	//	Log.info("search");
		Reporter.log("search");
	}
	
	@Test(priority=5)
	public void addToCart() {
		SoftAssert as = new SoftAssert();
		as.assertTrue(true);
		as.assertAll();
		//Log.info("addToCart");
		Reporter.log("addToCart");
	}
	
	@Test (priority=4)
	public void logOut() {
		//Log.info("logOut");
		Reporter.log("addToCart");
	}
}
