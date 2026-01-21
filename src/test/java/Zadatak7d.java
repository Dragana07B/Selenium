import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7d {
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


        WebElement userNameTab = driver.findElement(By.id("username"));
        userNameTab.sendKeys("student");
        WebElement passwordTab = driver.findElement(By.id("password"));
        passwordTab.sendKeys("Password123");


        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();


        String pageHeaderExpected ="Logged In Successfully";
        WebElement pageHeader = driver.findElement(By.className("post-title"));
        String pageHeaderActual = pageHeader.getText();
        Assert.assertEquals(pageHeaderActual, pageHeaderExpected);



        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());
        logOutButton.click();


        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        wait.until(ExpectedConditions.urlToBe(expectedURL));
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement loginMessage = driver.findElement(By.id("login"));
        Assert.assertTrue(loginMessage.isDisplayed());

        //WebElement logOutButtonAfterLogout = driver.findElement(By.linkText("Log out"));
        boolean isPresent = false;
        try{
            isPresent= driver.findElement(By.linkText("Log out")).isDisplayed();

        }catch(Exception e){
            System.out.println(e);
        }
        Assert.assertFalse(isPresent);

    }
}

