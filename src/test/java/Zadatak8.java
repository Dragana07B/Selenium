import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.build.Plugin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import javax.swing.*;
import java.nio.Buffer;
import java.time.Duration;

public class Zadatak8 {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://practicetestautomation.com/");

    }


    @BeforeMethod
    public void pageSetUp(){

        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();
        WebElement testLoginPage = driver.findElement(By.linkText("Test Login Page"));
        testLoginPage.click();

    }


    @Test(priority = 10)
    public void userCanLogin() {
        WebElement usrenameField = driver.findElement(By.id("username"));
        WebElement passworkField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));
        usrenameField.clear();
        passworkField.clear();

        String username = "student";
        String password = "Password123";
        usrenameField.sendKeys(username);
        passworkField.sendKeys(password);
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());

        String expecterUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertTrue(driver.getCurrentUrl().equals(expecterUrl));

    }

    @Test(priority = 10)
    public void userCanLogout() {
        WebElement usrenameField = driver.findElement(By.id("username"));
        WebElement passworkField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));
        usrenameField.clear();
        passworkField.clear();

        String username = "student";
        String password = "Password123";
        usrenameField.sendKeys(username);
        passworkField.sendKeys(password);
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        logOutButton.click();
        WebElement submitButtonAfterLogout = driver.findElement(By.id("submit"));
        Assert.assertTrue(submitButtonAfterLogout.isDisplayed());
    }




    @Test(priority = 20)
    public void userCanNotLoginWithInvalidUsername(){
        WebElement usrenameField = driver.findElement(By.id("username"));
        WebElement passworkField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));
        usrenameField.clear();
        passworkField.clear();

        String username = "Nostudent";
        String password = "Password123";
        usrenameField.sendKeys(username);
        passworkField.sendKeys(password);
        submitButton.click();

        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());
        Assert.assertTrue(errorMessage.getText().contains("Your username is invalid!"));

    }

    @Test(priority = 30)
    public void UserCanNotLoginWithEmptyUsernameField(){
        WebElement usrenameField = driver.findElement(By.id("username"));
        WebElement passworkField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));
        usrenameField.clear();
        passworkField.clear();

        String username = "";
        String password = "Password123";
        usrenameField.sendKeys(username);
        passworkField.sendKeys(password);
        submitButton.click();

        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());
        Assert.assertTrue(errorMessage.getText().contains("Your username is invalid!"));
    }


    @Test (priority = 40)
    public void UserCanNotLoginWithInvalidPassword(){
        WebElement usrenameField = driver.findElement(By.id("username"));
        WebElement passworkField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));
        usrenameField.clear();
        passworkField.clear();

        String username = "student";
        String password = "Password";
        usrenameField.sendKeys(username);
        passworkField.sendKeys(password);
        submitButton.click();

        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());
        Assert.assertTrue(errorMessage.getText().contains("Your password is invalid!"));

    }

    @AfterMethod
    public void clearDate(){
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }



}
