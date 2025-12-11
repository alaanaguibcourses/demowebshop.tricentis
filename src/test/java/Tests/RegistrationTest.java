package Tests;

import Base.BaseTest;
import Pages.RegisterPage;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("User Management")
@Feature("Registration")
public class RegistrationTest extends BaseTest {

    @Test(description = "Verify that a user can register successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User registers with valid details")
    public void userRegistrationTest() {

        driver.get("https://demowebshop.tricentis.com/register");

        RegisterPage registerPage = new RegisterPage(driver);

        String randomEmail = "user" + System.currentTimeMillis() + "@test.com";

        registerPage.registerUser(randomEmail);

        String resultText = driver.findElement(By.className("result")).getText();

        Assert.assertEquals(resultText, "Your registration completed",
                "Registration message should appear after successful registration");

    }
}
