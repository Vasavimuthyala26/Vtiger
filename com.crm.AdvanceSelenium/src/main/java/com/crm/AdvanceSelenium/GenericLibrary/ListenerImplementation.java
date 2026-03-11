package com.crm.AdvanceSelenium.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener {
	
	public ExtentTest tests;
	public ExtentReports report;
	JavaUtitlity j=new JavaUtitlity();;

	@Override
	public void onTestStart(ITestResult result) {
		//which test script name is falling that it will show based on below method
		String methodname = result.getName();
		tests=report.createTest(methodname);
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		tests.log(Status.PASS, name+"passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String name = result.getName();
		tests.log(Status.FAIL, name+"failed");
	
		String data = j.getDateAndTime("DD-MM-YYYY hh-mm-ss");
		TakesScreenshot t = (TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/"+name+data+".png");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getName();
		tests.log(Status.SKIP, name+"skippsed");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		String dateandtime=j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/report"+dateandtime+".html");
		reporter.config().setDocumentTitle("Automation Reports");
		reporter.config().setReportName("Vtiger Execution Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("Url", "https://localhost:8888");
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("TestEngineer", "Muthyala Vasavi");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		
		report.flush();
	}
	
	

}
