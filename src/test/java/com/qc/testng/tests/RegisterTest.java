package com.qc.testng.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qc.testng.utils.Constants;

public class RegisterTest extends BaseIntegration{

	@BeforeMethod
	public void locateElement() {
		if(getActiveDriver().getTitle().equals(Constants.exploginTitle)) {
			regPageLink = getActiveDriver().findElement(By.linkText("Register a new membership"));
			regPageLink.click();
		}
		rName = getActiveDriver().findElement(By.id("name"));
		rName.clear();
		rMobile = getActiveDriver().findElement(By.id("mobile"));
		rMobile.clear();
		rEmail = getActiveDriver().findElement(By.id("email"));
		rEmail.clear();
		rPass = getActiveDriver().findElement(By.id("password"));
		rPass.clear();
		rSubmit = getActiveDriver().findElement(By.className("btn-primary"));
	}
	
	@Test(dataProvider = "registerData")
	public void doRegister(String testName, String uName, String uMobile, String uEmail, String uPass) {
		tName = testName;
		rName.sendKeys(uName);
		rMobile.sendKeys(uMobile);
		rEmail.sendKeys(uEmail);
		rPass.sendKeys(uPass);
		rSubmit.click();
	}
	
	@AfterMethod
	public void doAssert() throws InterruptedException {
		if(tName.equals("All are valid")) {
			actResult = test.handleAlert(getActiveDriver());
			expResult = Constants.expAlertText;
		}else {
			actResult = getActiveDriver().getTitle();
			expResult = Constants.expRegTitle;
		}
		Assert.assertEquals(actResult, expResult);
		Thread.sleep(2000);
	}
}
