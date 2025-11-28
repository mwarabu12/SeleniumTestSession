package login;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTests {

    @Test
    public void testLogin() {
        goToHomePage();

        LoginPage login = homePage.clickLoginButton();

        login.enterEmail("baracka28@gmail.com");
        login.enterPassword("baracka");
        login.clickLoginButton();
    }
}
