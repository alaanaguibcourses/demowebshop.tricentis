package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    By emailField = By.id("Email");
    By passwordField = By.id("Password");
    By loginButton = By.className("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String pass) {
        type(emailField, email);
        type(passwordField, pass);
        click(loginButton);
    }

    public String getLoginError() {
        return driver.findElement(By.cssSelector(".message-error")).getText();
    }

}
