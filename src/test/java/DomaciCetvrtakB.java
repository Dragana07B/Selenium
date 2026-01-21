import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DomaciCetvrtakB {
    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");


        String validUserName2 = "locked_out_user";
        String validPassword = "secret_sauce";

        WebElement UsernameTab = driver.findElement(By.id("user-name"));
        UsernameTab.clear();
        UsernameTab.sendKeys(validUserName2);

        WebElement PasswordTab = driver.findElement(By.id("password"));
        PasswordTab.clear();
        PasswordTab.sendKeys(validPassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        String expectedUrl = "https://www.saucedemo.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

        WebElement errorMesagge = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(errorMesagge.isDisplayed());
        Assert.assertTrue(errorMesagge.getText().contains("Epic sadface: Sorry, this user has been locked out."));

        //pisala sam asertacije da mi prodju testovi jer ocekujem da necu moci da se ulogujem sa ovim userom jer je blokiran

    }
}
