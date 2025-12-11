package Tests;

import Base.BaseTest;
import Pages.*;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveItemFromCartTest extends BaseTest {

    @Test
    @Description("Verify user can remove an item from the cart")
    public void testRemoveItemFromCart() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.search("computer");
        search.openFirstResult();
        product.addItemToCart();
        cart.openCart();
        driver.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();
        String emptyMessage = driver.findElement(By.className("order-summary-content")).getText();
        Assert.assertTrue(
                emptyMessage.contains("Your Shopping Cart is empty"),
                "Cart should be empty after removing item!"
        );
    }
}
