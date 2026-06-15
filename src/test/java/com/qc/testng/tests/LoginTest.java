package com.qc.testng.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qc.testng.utils.Constants;
import com.qc.testng.utils.Locators;

public class LoginTest extends BaseIntegration {

	@BeforeMethod
	public void locateElement() {
		email = driver.findElement(By.xpath(Locators.emailLoc));
		email.clear();
		pass = driver.findElement(By.xpath(Locators.passLoc));
		pass.clear();
		signin = driver.findElement(By.xpath(Locators.signinLoc));
	}

	@Test(dataProvider = "loginData")
	public void doLogin(String testName, String uName, String uPass) {
		tName = testName;
		email.sendKeys(uName);
		pass.sendKeys(uPass);
		signin.click();
	}

	@AfterMethod
	public void doAssert() throws InterruptedException {
		String actResult = driver.getTitle();
		if (tName.equals("Both are valid")) {
			Assert.assertEquals(actResult, Constants.expDashTitle);
			doLogout();
		} else {
			Assert.assertEquals(actResult, Constants.exploginTitle);
		}
		Thread.sleep(2000);
	}

	public void doLogout() {
		logout = driver.findElement(By.id("hlogout"));
		logout.click();
	}
}
