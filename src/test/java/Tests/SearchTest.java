package Tests;

import Base.BaseTest;
import Pages.SearchPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Product Search")
@Feature("Search Functionality")
public class SearchTest extends BaseTest {

    @Test(description = "Verify that search returns results")
    @Story("User searches for items")
    @Severity(SeverityLevel.NORMAL)
    public void searchProductTest() {

        driver.get("https://demowebshop.tricentis.com/search?q=computer");

        SearchPage searchPage = new SearchPage(driver);

        searchPage.openFirstResult();

        String productTitle = driver.getTitle().toLowerCase();

        Assert.assertTrue(productTitle.contains("computer"),
                "The product title should contain the search term");
    }
}
