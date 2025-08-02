package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

	@Test
	public void extentreport() throws Throwable {

		String path = System.getProperty("user.dir") + "//test-output//ExtentReport.html";
		File file = new File(path);

		ExtentReports extentReport = new ExtentReports();
		// Setting the information for report
		extentReport.setSystemInfo("Operationg system", System.getProperty("OS.name"));
		extentReport.setSystemInfo("JAVA Version", System.getProperty("java.version"));
		extentReport.setSystemInfo("Executed By", System.getProperty("user.name"));
		
		ExtentSparkReporter exp = new ExtentSparkReporter(file);
		// Setting the name and title for extent report
		exp.config().setReportName("Extent report name DEMO_Name");
		exp.config().setDocumentTitle("Extent report title DEMO_Title");

		// Attaching the extent report with the extent spark reporter
		extentReport.attachReporter(exp);

		ExtentTest test1 = extentReport.createTest("Santy test");
		test1.pass("Massage-SmokeTestPass");
		test1.log(Status.INFO, "URL Opened");
		test1.log(Status.INFO, "Chrome opened");
		test1.log(Status.INFO, "Chrome closed");
		test1.log(Status.INFO, "execution completed");

		ExtentTest test2 = extentReport.createTest("Massage-SanityTest");
		test2.fail("Massage-SanityTestPass");
		test2.addScreenCaptureFromPath(System.getProperty("user.dir") + "\\screenshots\\Capture.JPG");

		ExtentTest test3 = extentReport.createTest("Massage-RegressionTest");
		test3.skip("Massage-RegressionTestPass");

		extentReport.flush();

		// To automatically open the report
		Desktop.getDesktop().browse(file.toURI());
	}

}
