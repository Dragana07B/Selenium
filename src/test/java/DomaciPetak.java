import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DomaciPetak {
    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        try {
            WebElement continueShoppingButton = driver.findElement(By.className("a-button-text"));
            continueShoppingButton.click();
        } catch (Exception e) {
        }

        //proveravam da li je korpa prazna
        WebElement cartNumberBeforeAddingItem = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartNumberBeforeAddingItem.getText(),"0");

        WebElement cartButton = driver.findElement(By.id("nav-cart-text-container"));
        cartButton.click();
        WebElement cartMessageEmpty = driver.findElement(By.cssSelector("h3[class='a-size-large a-spacing-top-base sc-your-amazon-cart-is-empty']"));
        String messageEmpty = "Your Amazon Cart is empty";
        Assert.assertTrue(cartMessageEmpty.getText().contains(messageEmpty));


        driver.navigate().back();

        WebElement itemTitle = driver.findElement(By.id("productTitle"));
        String expectedItemTitle = itemTitle.getText();

        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
        addToCartButton.click();

        WebElement cartNumberAfterAddingItem = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartNumberAfterAddingItem.getText(),"1");

        WebElement addedtoCartMessage = driver.findElement(By.cssSelector("h1[class='a-size-medium-plus a-color-base sw-atc-text a-text-bold']"));
        String messagegAddedToCart = "Added to cart";
        WebElement until = wait.until(ExpectedConditions.visibilityOf(addedtoCartMessage));
        Assert.assertTrue(addedtoCartMessage.getText().contains(messagegAddedToCart));

        WebElement goToCart = driver.findElement(By.id("sw-gtc"));
        goToCart.click();


        WebElement itemTitleInCart = driver.findElement(By.className("a-truncate-cut"));
        Assert.assertEquals(itemTitleInCart.getText(),expectedItemTitle);



        driver.navigate().back();

        driver.manage().deleteAllCookies();

        WebElement cartButtonAfter = driver.findElement(By.id("nav-cart-text-container"));
        cartButtonAfter.click();
        WebElement cartMessageEmptyAfter = driver.findElement(By.cssSelector("h3[class='a-size-large a-spacing-top-base sc-your-amazon-cart-is-empty']"));
        String messageEmptyAfter = "Your Amazon Cart is empty";
        Assert.assertTrue(cartMessageEmptyAfter.getText().contains(messageEmptyAfter));
    }

}
