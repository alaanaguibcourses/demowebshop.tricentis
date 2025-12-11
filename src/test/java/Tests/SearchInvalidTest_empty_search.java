package Tests;

import Base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
public class SearchInvalidTest_empty_search extends BaseTest {
    @Test
    @Description("Verify that empty search shows warning message")
    public void testEmptySearch() {
        driver.get("https://demowebshop.tricentis.com/search");
        driver.findElement(By.cssSelector("input.button-1.search-box-button")).click();
        String warning = driver.findElement(By.className("warning")).getText();
        Assert.assertTrue(
                warning.contains("Search term minimum"),
                "Empty search should show minimum character warning."
        );

    }
}
