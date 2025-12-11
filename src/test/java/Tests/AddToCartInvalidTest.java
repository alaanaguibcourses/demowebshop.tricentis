package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.SearchPage;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class AddToCartInvalidTest extends BaseTest {

    @Test
    @Description("Verify that user cannot add a non-existing product to the cart")
    public void testInvalidAddToCart() {

        driver.get("https://demowebshop.tricentis.com");

        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);

        home.search("product12345");

        String noResult = driver.findElement(By.className("no-result")).getText();

        Assert.assertTrue(noResult.contains("No products were found"),
                "Search should show 'no products found' message for invalid product."
        );

    }
}
