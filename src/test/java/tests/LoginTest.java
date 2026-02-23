package tests;

import BaseTest.BaseTest;
import actions.LoginActions;
import org.testng.annotations.Test;
import pages.LoginPage;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void shouldLoginSuccessfully() {
        LoginPage login = new LoginPage(page);
        login.login("standard_user", "secret_sauce");
    }
}
