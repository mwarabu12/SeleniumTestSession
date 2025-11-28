package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import pages.HomePage;

public class BaseTests {
    protected WebDriver driver;
    protected HomePage homePage;
    protected String homeUrl = "https://www.automationexercise.com/";

    public BaseTests() {}

    @BeforeTest
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
    }

    public void goToHomePage() {
        driver.get(homeUrl);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
