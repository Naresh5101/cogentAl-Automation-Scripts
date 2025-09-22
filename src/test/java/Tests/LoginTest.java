package Tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.StartPage;

public class LoginTest extends BaseTest {
	
	 @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {
	        return new Object[][]{
	            {"naresh@cogentai.com", "Code$2025", true},    // ✅ valid creds
	            {"wrong@cogentai.com", "Code$2025", false},    // ❌ invalid email
	            {"naresh@cogentai.com", "WrongPass123", false}, // ❌ invalid password
	            {"", "Code$2025", false},                      // ❌ blank email
	            {"naresh@cogentai.com", "", false},            // ❌ blank password
	        };
	    }

	    @Test(dataProvider = "loginData")
	    public void logintest(String email, String pass, boolean expectedSuccess) {
	        LoginPage loginPage = new LoginPage(driver);
	        
	        loginPage.loginCred(email, pass);

	        if (expectedSuccess) {
	            Assert.assertTrue(loginPage.isLoginSuccessful(),
	                    "Expected success but login failed!");
	            System.out.println("✅ SUCCESS: Login successful for -> " 
	                                + email + " | Message: " 
	                                + loginPage.getSuccessMessage());
	        } else {
	            Assert.assertTrue(loginPage.isLoginFailed(),
	                    "Expected failure but login succeeded!");
	            System.out.println("❌ FAILURE: Login failed for -> " 
	                                + email + " | Error: " 
	                                + loginPage.getErrorMessage());
	        }
	        
	    }
	    
	   
	}
