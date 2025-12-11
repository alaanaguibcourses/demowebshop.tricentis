package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {

    By firstProduct = By.xpath("(//h2[@class='product-title']/a)[1]");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void openFirstResult() {
        click(firstProduct);
    }
}
