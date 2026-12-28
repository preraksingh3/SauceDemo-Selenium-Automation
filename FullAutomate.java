import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FullAutomate {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@type = 'submit']")).click();
        
        driver.findElement(By.xpath("//button[text() = 'Add to cart']")).click();
        driver.findElement(By.xpath("//a[@class = 'shopping_cart_link']")).click();
        driver.findElement(By.id("checkout")).click();
        
        driver.findElement(By.id("first-name")).sendKeys("arju");
        driver.findElement(By.id("last-name")).sendKeys("singh");
        driver.findElement(By.id("postal-code")).sendKeys("223233");
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("finish")).click();
        
        String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header"))).getText();
        System.out.println(msg.equals("Thank you for your order!")? "PASS" : "FAIL");
        System.out.println(msg);
        
        driver.quit();
	}

}
