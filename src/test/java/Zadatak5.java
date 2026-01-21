import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        WebElement practicebutton = driver.findElement(By.id("menu-item-20"));
        practicebutton.click();
        Thread.sleep(1000);
        WebElement logInPageButton = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/']"));
        logInPageButton.click();
        WebElement userNameTab = driver.findElement(By.id("username"));
        userNameTab.sendKeys("student");
        Thread.sleep(1000);
        WebElement passwordTab = driver.findElement(By.id("password"));
        passwordTab.sendKeys("Password123");
        Thread.sleep(1000);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        String pageHeaderExpected ="Logged In Successfully";
        WebElement pageHeader = driver.findElement(By.className("post-title"));
        String pageHeaderActual = pageHeader.getText();
        Assert.assertEquals(pageHeaderActual, pageHeaderExpected);

        WebElement image = driver.findElement(By.className("custom-logo-link"));
        Assert.assertTrue(image.isDisplayed());

    }
}
