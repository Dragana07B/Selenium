import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak6 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        Thread.sleep(3000);
        WebElement logInButton = driver.findElement(By.cssSelector("a[href='https://wordpress.com/log-in/']"));
        logInButton.click();

        String validUserEmail = "dwlagana";
        String validPassword = "agdA456";

        WebElement userNameEmailFieald = driver.findElement(By.id("usernameOrEmail"));
        userNameEmailFieald.clear();
        userNameEmailFieald.sendKeys(validUserEmail);
        Thread.sleep(2000);

        WebElement continueButton = driver.findElement(By.className("login__form-action"));
        continueButton.click();

        WebElement passwordField = driver.findElement(By.id("password"));
        //passwordField.clear();
        Thread.sleep(3000);
        passwordField.sendKeys(validPassword);
        Thread.sleep(2000);

        WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        submitButton.click();


        Thread.sleep(6000);
        String expectedURL = "https://wordpress.com/sites";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);


        //Thread.sleep(6000);
        WebElement helloMassageUser = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(helloMassageUser.isDisplayed());
        Assert.assertTrue(helloMassageUser.getText().contains(validUserEmail));


        Thread.sleep(3000);
        helloMassageUser.click();

        String expectedURL2 = "https://wordpress.com/me";
        String actualURL2 = driver.getCurrentUrl();
        Assert.assertEquals(actualURL2, expectedURL2);






    }
}
