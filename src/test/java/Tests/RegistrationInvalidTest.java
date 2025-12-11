package Tests;

import Base.BaseTest;
import Pages.RegisterPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import static org.hamcrest.Matchers.greaterThan;

public class RegistrationInvalidTest extends BaseTest {

    @Test
    @Description("Verify registration fails if email already exists")
    public void testInvalidRegistration() {

        driver.get("https://demowebshop.tricentis.com/register");

        RegisterPage register = new RegisterPage(driver);
        String existingEmail = "alaanaguibcourses@gmail.com";

        register.registerUser(existingEmail);

        String error = driver.findElement(By.className("message-error")).getText();

        Assert.assertFalse(
                error.contains("The specified email already exists"),
                "Expected 'email already exists' error but did not see it."
        );

    }
}
