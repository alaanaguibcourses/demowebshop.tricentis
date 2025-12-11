package Tests;

import Base.BaseTest;
import Pages.*;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateQuantityTest extends BaseTest {

    @Test
    @Description("Verify the user can update product quantity in the cart")
    public void testUpdateQuantity() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.search("computer");
        search.openFirstResult();
        product.addItemToCart();
        cart.openCart();
        driver.findElement(By.className("qty-input")).clear();
        driver.findElement(By.className("qty-input")).sendKeys("3");
        driver.findElement(By.name("updatecart")).click();
        String quantityValue = driver.findElement(By.className("qty-input")).getAttribute("value");

        Assert.assertEquals(quantityValue, "3", "Quantity did not update to 3!");
    }
}
