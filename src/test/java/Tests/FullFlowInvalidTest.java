package Tests;

import Base.BaseTest;
import Pages.*;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class FullFlowInvalidTest extends BaseTest {

    @Test
    @Description("Full flow should fail if registration email is already used")
    public void fullFlowInvalid() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);

        String existingEmail = "alaanaguibcourses@gmail.com";

        home.openRegister();
        register.registerUser(existingEmail);

        String error = driver.findElement(By.className("message-error")).getText();

        Assert.assertTrue(
                error.contains("email already exists"),
                "Flow should stop because email is already registered!"
        );

    }
}
