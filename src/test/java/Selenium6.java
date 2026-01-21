import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Selenium6 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        //wait mora da se pozove kasnije u zadatku uz uslov (red41)


        WebElement logInButton = driver.findElement(By.cssSelector("a[href='https://wordpress.com/log-in/']"));
        logInButton.click();

        String validUserEmail = "dwlagana";
        String validPassword = "agdA456";

        WebElement userNameEmailFieald = driver.findElement(By.id("usernameOrEmail"));
        userNameEmailFieald.clear();
        userNameEmailFieald.sendKeys(validUserEmail);


        WebElement continueButton = driver.findElement(By.className("login__form-action"));
        continueButton.click();

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("password"))));

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys(validPassword);

        WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        submitButton.click();


        wait.until(ExpectedConditions.urlToBe("https://wordpress.com/sites"));
        String expectedURL = "https://wordpress.com/sites";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement helloMassageUser = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(helloMassageUser.isDisplayed());
        Assert.assertTrue(helloMassageUser.getText().contains(validUserEmail));


        helloMassageUser.click();






    }
}
