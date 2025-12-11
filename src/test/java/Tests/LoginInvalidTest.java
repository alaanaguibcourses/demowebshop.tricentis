package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginInvalidTest extends BaseTest {

    @Test
    @Description("Verify login fails with invalid credentials")
    public void testInvalidLogin() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLogin();
        login.login("wrongemail@test.com", "InvalidPassword!");

        String errorMsg = login.getLoginError();

        Assert.assertTrue(
                errorMsg.contains("Login was unsuccessful"),
                "Error message NOT shown for valid login!"
        );

    }
}
