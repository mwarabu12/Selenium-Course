package login;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SecureAreaPage;

import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTests {

    @Test
    public void testSuccessfulLogin(){
        LoginPage loginPage = homePage.clickFormAuthentication();
        SecureAreaPage secureAreaPage = loginPage.loginToSite("tomsmith", "SuperSecretPassword!");
        assertTrue(secureAreaPage.getAlertText().contains("You logged into a secure area!"), "Alert text incorrect");
    }
}
