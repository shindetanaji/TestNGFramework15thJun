package com.qc.testng.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;

import com.qc.testng.utils.TestUtil;

public class BaseIntegration {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	WebElement logPageLink, email, pass, signin, logout;
	WebElement regPageLink, rName, rMobile, rEmail, rPass, rSubmit;
	Properties prop;
	TestUtil test = new TestUtil();
	String tName, expResult, actResult;
	
	@BeforeClass
	public void doSetup() throws IOException {
		prop = test.readProp();
		if(prop.getProperty("browser").equals("chrome")) {
			driver.set(new ChromeDriver());
		}else if(prop.getProperty("browser").equals("edge")) {
			driver.set(new EdgeDriver());;
		}else {
			driver.set(new FirefoxDriver());
		}
		driver.get().manage().window().maximize();
		driver.get().get(prop.getProperty("siteUrl"));
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@DataProvider
	public Object[][] loginData() throws IOException{
		return test.readExcelData("Sheet1");
	}
	
	@DataProvider
	public Object[][] registerData() throws IOException{
		return test.readExcelData("Sheet2");
	}
	
	@AfterClass
	public void tearDown() {
		if (getActiveDriver() != null) {
	        getActiveDriver().quit();
	        driver.remove();
	    }
	}
	
	public static WebDriver getActiveDriver() {
		return driver.get();
	}
}
