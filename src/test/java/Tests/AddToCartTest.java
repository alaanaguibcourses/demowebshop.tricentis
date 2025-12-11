package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductPage;
import Pages.SearchPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    @Description("Verify user can add a product to the cart successfully")
    public void addProductToCart() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.search("computer");
        search.openFirstResult();
        product.addItemToCart();
        cart.openCart();

        Assert.assertTrue(cart.isProductInCart(), "Product was NOT added to cart!");

    }
}
