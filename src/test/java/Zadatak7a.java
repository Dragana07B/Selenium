import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7a {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://practicetestautomation.com/");



        WebElement practicebutton = driver.findElement(By.id("menu-item-20"));
        practicebutton.click();
        WebElement logInPageButton = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/']"));
        logInPageButton.click();

        String emptyUsername ="";
        String validPassword = "Password123";

        WebElement userNameTab = driver.findElement(By.id("username"));
        userNameTab.clear();
        userNameTab.sendKeys(emptyUsername);

        WebElement passwordTab = driver.findElement(By.id("password"));
        passwordTab.clear();
        passwordTab.sendKeys(validPassword);

        wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        wait.until(ExpectedConditions.urlToBe(expectedURL));
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);


        WebElement errorMassgae = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMassgae.isDisplayed());
        Assert.assertTrue(errorMassgae.getText().contains("Your username is invalid"));

    }
}



