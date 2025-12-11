package Tests;

import Base.BaseTest;
import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FullFlowTest extends BaseTest {

    @Test
    public void fullFlow() {
        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        RegisterPage register = new RegisterPage(driver);
        LoginPage login = new LoginPage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        String email = "user" + System.currentTimeMillis() + "@mail.com";

        // Register
        home.openRegister();
        register.registerUser(email);

        // Logout not needed; site auto-logs in

        // Search product
        home.search("computer");
        search.openFirstResult();

        // Add to cart
        product.addItemToCart();
        cart.openCart();

        Assert.assertTrue(cart.isProductInCart());

    }
}
