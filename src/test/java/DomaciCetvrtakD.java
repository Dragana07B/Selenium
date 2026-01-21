import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DomaciCetvrtakD {
    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");


        String invalidUsername = "no_standard_user";
        String validPassword = "secret_sauce";

        WebElement UsernameTab = driver.findElement(By.id("user-name"));
        UsernameTab.clear();
        UsernameTab.sendKeys(invalidUsername);

        WebElement PasswordTab = driver.findElement(By.id("password"));
        PasswordTab.clear();
        PasswordTab.sendKeys(validPassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        String expectedUrl = "https://www.saucedemo.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

        WebElement messageError = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(messageError.isDisplayed());
        String messagetext = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertTrue(messageError.getText().contains(messagetext));


        //ista poruka se dobija i kad stavim invalid password i kad u oba polja unesem pogresene kredencijale
        //pa nisam pravila posebnu klasu i za te slucajeve

    }
}
