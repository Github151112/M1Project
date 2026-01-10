package com.Ecommerce.LoginFunctionality;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Ecommerce.GenericLib.BaseTest;
import com.Ecommerce.GenericLib.CustomeListener;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.LoginPage;

@Listeners(CustomeListener.class)
public class LoginTest extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws EncryptedDocumentException, IOException {
		return e.readAllData(EXCELPATH, LOGINSHEET);
	}

	@Test(dataProvider = "loginData", groups = { "ST", "FT" })
	public void loginFunctionality1(String username, String password) {

		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		//Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Login");
		SoftAssert s = new SoftAssert();
		s.assertEquals(driver.getTitle(), "Demo Web Shop. Login");
		LoginPage ll = new LoginPage(driver);
		ll.loginFunctionality(username, password);
		Assert.assertEquals(lp.getLogoutLink().isDisplayed(), true);
		s.assertAll();

	}

}
