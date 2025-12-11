package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    By registerLink = By.className("ico-register");
    By loginLink = By.className("ico-login");
    By searchBox = By.id("small-searchterms");
    By searchButton = By.cssSelector("input.button-1.search-box-button");

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public String getLoggedUserName() {
        return driver.findElement(By.className("account")).getText();
    }

    public void openRegister() {
        click(registerLink);
    }

    public void openLogin() {
        click(loginLink);
    }

    public void search(String text) {
        type(searchBox, text);
        click(searchButton);
    }
}
