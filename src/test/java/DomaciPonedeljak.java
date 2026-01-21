import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class DomaciPonedeljak {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void pageSetup() {
        driver.navigate().to("https://demoqa.com/login");
        driver.manage().deleteAllCookies();
    }

    @Test
    public void TestLoginManuel() {

    String username = "testuser";
    String password1 = "Password@123";

    WebElement usernameField = driver.findElement(By.id("userName"));
    WebElement passwordField = driver.findElement(By.id("password"));
    WebElement loginButton = driver.findElement(By.id("login"));
    usernameField.sendKeys(username);
    passwordField.sendKeys(password1);
    loginButton.click();

    WebElement textMessage = driver.findElement(By.id("loading-label"));
    wait.until(ExpectedConditions.visibilityOf(textMessage));
    Assert.assertTrue(textMessage.isDisplayed());

    WebElement logoutButton = driver.findElement(By.cssSelector(".btn.btn-primary"));
    Assert.assertTrue(logoutButton.isDisplayed());

    WebElement userNameText = driver.findElement(By.id("userName-label"));
    Assert.assertTrue(userNameText.isDisplayed());

}


    @Test
    public void TestloginWithCookies() throws InterruptedException {

        Cookie cookie1 = new Cookie("userName","testuser");
        Cookie cookie2 = new Cookie("userID", "c10e212c-6928-4f60-ac54-2b2e42fc3723");
        Cookie cookie3 = new Cookie("token", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyTmFtZSI6InRlc3R1c2VyIiwicGFzc3dvcmQiOiJQYXNzd29yZEAxMjMiLCJpYXQiOjE3Njg2Nzk0Mjl9.sPl-JTfS6Qs73ErbSjoCWvNPQe0IXYA_XOehleaxBqw");
        Cookie cookie4 = new Cookie("expires", "2026-01-24T19%3A50%3A29.805Z");
        driver.manage().deleteAllCookies();
        driver.manage().addCookie(cookie1);
        driver.manage().addCookie(cookie2);
        driver.manage().addCookie(cookie3);
        driver.manage().addCookie(cookie4);

        driver.navigate().refresh();


        WebElement textMessage = driver.findElement(By.id("loading-label"));
        Assert.assertTrue(textMessage.isDisplayed());
        Assert.assertTrue(textMessage.getText().contains("You are already logged in. View your profile."));


        WebElement logoutButton = driver.findElement(By.cssSelector(".btn.btn-primary"));
        Assert.assertTrue(logoutButton.isDisplayed());

        WebElement userNameText = driver.findElement(By.id("userName-label"));
        Assert.assertTrue(userNameText.isDisplayed());

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        WebElement loginButton = driver.findElement(By.id("login"));
        Assert.assertTrue(loginButton.isDisplayed());

        }

        @AfterMethod
        public void clearData(){
            //driver.manage().deleteAllCookies();
        }

        @AfterClass
        public void tearDown(){
            //driver.quit();
            }





}
