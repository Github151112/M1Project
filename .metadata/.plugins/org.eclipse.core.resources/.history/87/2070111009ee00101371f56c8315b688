package com.Ecommerce.RegisterFunctionality;

import org.testng.annotations.Test;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLib.BaseTest;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.RegisterPage;

public class RegisterMutipleTest extends BaseTest {

	@DataProvider(name = "RegisterData")
	public Object[][] registerData() {
		Object[][] data = new Object[3][4];

		data[0][0] = "anjali";
		data[0][1] = "jha";
		data[0][2] = "anjlswdefrgisdfghj@gmail.com";
		data[0][3] = "123456";

		data[1][0] = "ashwini";
		data[1][1] = "bhardwaj";
		data[1][2] = "ashsdfgwdfokijhdfgvbgkijsdfgikjuhygfdsdfvini48155@gmail.com";
		data[1][3] = "123456";

		data[2][0] = "himani";
		data[2][1] = "dhas";
		data[2][2] = "himswdefrgaidefgrtfufsdefgvghygfniuypoijuhygfswdfidokijuh48155@gmail.com";
		data[2][3] = "123456";

		return data;
	}

	@Test(dataProvider = "RegisterData", groups = { "ST", "RT" })
	public void register(String firstName, String lastName, String email, String password)
			throws InterruptedException, EncryptedDocumentException, IOException {

		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.automateRegisterFunctionality(firstName, lastName, email, password);
		lp.getLogoutLink().click();

	}

}
