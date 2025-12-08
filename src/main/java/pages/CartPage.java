package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By productsLink = By.cssSelector("#header > div > div > div > div.col-sm-8 > div > ul > li:nth-child(2) > a");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickProductsLink() {
        HomePage linkTest = homePage.click();
        driver.findElement(productsLink).click();
    }
}
