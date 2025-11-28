package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LinksPages {
    private WebDriver driver;

    private By productsLink = By.linkText("Products");
    private By cartLink = By.linkText("Cart");

    public LinksPages(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductsLinkClickable() {
        return driver.findElement(productsLink).isDisplayed() && driver.findElement(productsLink).isEnabled();
    }

    public void clickLinks(String linkText) {
        driver.findElement(By.linkText(linkText)).click();
    }

    public void clickProductsLink() {
        clickLinks("AutomationExercise");
    }

    public void clickCartLink() {
        driver.findElement(cartLink).click();
    }

}
