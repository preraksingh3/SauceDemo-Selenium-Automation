import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage {
    private WebDriver driver;

    private By finish = By.id("finish");
    private By message = By.className("complete-header");

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFinish() {
        driver.findElement(finish).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(message).getText();
    }
}
