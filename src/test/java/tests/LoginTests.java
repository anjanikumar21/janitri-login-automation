package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

	@Test
	public void testLoginWithEmptyFieldsShowsError() {
	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.clickLogin();

	    String error = loginPage.getErrorMessage();
	    Assert.assertTrue(error.length() > 0, "Expected error message when logging in with empty fields.");
	}

    @Test
    public void testPasswordMaskedbutton() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("dummyPass");
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked by default.");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible after toggling eye icon.");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserId("wrong@user.com");
        loginPage.enterPassword("wrongpass");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.length() > 0, "Expected error message to be shown on invalid login.");
    }
}
