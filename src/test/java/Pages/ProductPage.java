package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    By addToCartButton = By.cssSelector("input.button-1.add-to-cart-button");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addItemToCart() {
        click(addToCartButton);
    }
}
