package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    By cartLink = By.className("ico-cart");
    By productRows = By.cssSelector(".cart-item-row");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        click(cartLink);
    }

    public boolean isProductInCart() {
        return driver.findElements(productRows).size() > 0;
    }
}
