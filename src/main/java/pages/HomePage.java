package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    private By loginButton = By.cssSelector("a[href='/login']");
    private By productsLink = By.linkText("Products");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return new LoginPage(driver);
    }

    public CartPage clickToProductsPage() {
        driver.findElement(productsLink).click();
        return new CartPage(driver);
    }
}
