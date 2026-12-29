import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@SuppressWarnings("deprecation")
public class LoginTestNG {
    WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void invalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "wrong_password");
        String msg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(msg.contains("do not match"));
    }

    @Test
    public void addToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpack();
        productsPage.openCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    @Test
    public void checkout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpack();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.makeCheckOut();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }

    @Test
    public void fillCheckoutDetails() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpack();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.makeCheckOut();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillDetails("Prerak", "Singh", "301001");

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void completeOrder() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpack();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.makeCheckOut();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillDetails("Prerak", "Singh", "301001");

        OverviewPage overviewPage = new OverviewPage(driver);
        overviewPage.clickFinish();
        Assert.assertEquals(overviewPage.getSuccessMessage(), "Thank you for your order!");
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        driver.quit();
    }
}
