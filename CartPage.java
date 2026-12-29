import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By checkOut = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void makeCheckOut() {
        driver.findElement(checkOut).click();
    }
}
