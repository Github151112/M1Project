package com.Ecommerce.LoginFunctionality;

import com.Ecommerce.GenericLib.FileUtility;

public class LoginTest {
	
	public static void main(String[] args) {
		
		FileUtility file = new FileUtility();
		
		String browser = file.readDataFromProperty("","browser");
		System.out.println(browser);
	}

}
