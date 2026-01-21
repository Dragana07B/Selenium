import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DomaciCetvrtakC {
    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");


        String validUserName3 = "problem_user";
        String validPassword = "secret_sauce";

        WebElement UsernameTab = driver.findElement(By.id("user-name"));
        UsernameTab.clear();
        UsernameTab.sendKeys(validUserName3);

        WebElement PasswordTab = driver.findElement(By.id("password"));
        PasswordTab.clear();
        PasswordTab.sendKeys(validPassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

        WebElement cartButton = driver.findElement(By.className("shopping_cart_link"));
        Assert.assertTrue(cartButton.isDisplayed());

        WebElement randomItemImage = driver.findElement(By.id("item_4_img_link"));
        Assert.assertTrue(randomItemImage.isDisplayed());


    }
}
