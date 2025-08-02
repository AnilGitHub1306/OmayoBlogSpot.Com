 package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportGeneration {
	
	@Test
	public static ExtentReports getExtentReport()  {
		
		String path=System.getProperty("user.dir")+"//test-output//ExtentReport.html"; 
	
		File file= new File(path);
	
		ExtentSparkReporter exp = new ExtentSparkReporter(file);
		
		//Setting the name and title for extent report
		exp.config().setReportName("Extent report name DEMO_Name");
		exp.config().setReportName("Extent report title DEMO_Title");
		
		ExtentReports extentReport = new ExtentReports();
		//Attaching the extent report with the extent spark reporter
		extentReport.attachReporter(exp);
		
		//Setting the information for report
		extentReport.setSystemInfo("Operationg system", System.getProperty("OS.name") );
		extentReport.setSystemInfo("JAVA Version", System.getProperty("java.version") );
		extentReport.setSystemInfo("Executed By", System.getProperty("user.name") );
		
		return extentReport;
		
	}

}
