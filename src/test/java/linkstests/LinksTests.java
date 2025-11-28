package linkstests;

import base.BaseTests;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LinksPages;
import static org.testng.AssertJUnit.assertTrue;

public class LinksTests extends BaseTests {
    private WebDriver driver;

//    public LinksTests(WebDriver driver) {
//        super(driver);
//    }

//    @Test
//    public void testProductsLinkClickable() {
//        driver.get(homeUrl);
//        LinksPages linksPages = new LinksPages(driver);
//        Assert.assertTrue(linksPages.isProductsLinkClickable(), "Products link is not clickable");
//    }

    @Test
    public void testNavigateToProductsPage() {
        driver.get(homeUrl);
        LinksPages linksPages = new LinksPages(driver);
        linksPages.clickProductsLink();
        String expectedUrl = "https://www.automationexercise.com/products";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Did not navigate to Products page");
    }
}
