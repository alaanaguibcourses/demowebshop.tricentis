package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    @Description("Verify that a user can log in successfully with valid credentials")
    public void testLogin() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLogin();
        login.login("alaanaguibcourses@gmail.com", "wKk@Y43$mxmmn");


        String loggedUser = home.getLoggedUserName();
        Assert.assertTrue(
                loggedUser.contains("alaanaguibcourses@gmail.com"),
                "Login failed! User email not visible in header."
        );

    }
}
