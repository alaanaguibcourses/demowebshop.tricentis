package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    By genderMale = By.id("gender-male");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirmPassword = By.id("ConfirmPassword");
    By registerButton = By.id("register-button");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String mail) {
        click(genderMale);
        type(firstName, "Test");
        type(lastName, "User");
        type(email, mail);
        type(password, "Test123!");
        type(confirmPassword, "Test123!");
        click(registerButton);
    }
}
