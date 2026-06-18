package com.qc.testng.utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qc.testng.tests.BaseIntegration;

public class TestNGReportGenerator implements ITestListener{

	ExtentReports extent = TestNGReportConfig.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test case passed");
	}

	public void onTestFailure(ITestResult result) {
		extentTest.get().log(Status.FAIL, "due to assertion failure");
		TakesScreenshot screen = (TakesScreenshot) BaseIntegration.getActiveDriver();
		File srcFile =screen.getScreenshotAs(OutputType.FILE);
		File destFile = new File("snap.jpg");
		try {
			FileHandler.copy(srcFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "skipped test cases");
	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
