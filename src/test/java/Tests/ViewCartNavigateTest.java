package Tests;

import Base.BaseTest;
import Pages.*;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ViewCartNavigateTest extends BaseTest {

    @Test
    @Description("Verify that user can view the cart using driver.navigate() after adding a product")
    public void testViewCartUsingNavigate() {
        driver.navigate().to("https://demowebshop.tricentis.com");
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);
        LoginPage login = new LoginPage(driver);

        home.openLogin();
        login.login("alaanaguibcourses@gmail.com", "wKk@Y43$mxmmn");

        String loggedUser = home.getLoggedUserName();  // You must add this in HomePage
        Assert.assertTrue(
                loggedUser.contains("alaanaguibcourses@gmail.com"),
                "Login failed! User email not visible in header."
        );
        home.search("computer");
        search.openFirstResult();
        product.addItemToCart();
        driver.navigate().to("https://demowebshop.tricentis.com/cart");
        Assert.assertTrue(
                cart.isProductInCart(),
                "Cart should contain at least one product but it's empty!"
        );
    }
}
