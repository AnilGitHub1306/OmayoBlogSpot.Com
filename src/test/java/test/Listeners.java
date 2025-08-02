package test;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;


public class Listeners extends BaseClassTest implements ITestListener {

	ExtentReports extentReport=null;
	ExtentTest extentTest=null;
	TakesScreenshot ts=null;
	
	@Override
	public void onStart(ITestContext context) {
		extentReport= ExtentReportGeneration.getExtentReport();
		
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		
		extentTest = extentReport.createTest(result.getMethod().getMethodName());
		extentTest.log(Status.INFO, result.getMethod().getMethodName()+" test execution started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.pass(result.getMethod().getMethodName()+" test is pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	extentTest.fail(result.getMethod().getMethodName()+" test is faild");
	
	try {
		result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
	} catch (Throwable e) {
		e.printStackTrace();
	}

	String screenShotName = result.getMethod().getMethodName();
//	try {
//		util.captureScreenshot(driver, screenShotName);
//	} catch (IOException e) {
//		e.printStackTrace();}

	ts =(TakesScreenshot)driver;
	File sourceFile= ts.getScreenshotAs(OutputType.FILE);
	File destFile = new File(System.getProperty("user.dir")+"//screenshot."+screenShotName+".jpg");
	
	try {
		FileHandler.copy(sourceFile, destFile);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
	
	
	

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.skip(result.getMethod().getMethodName()+" test is skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		extentReport.flush();
		
	}
}
