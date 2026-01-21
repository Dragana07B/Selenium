import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Selenium5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https:www.DuckDuckGo.com/");

        WebElement searchbar = driver.findElement(By.id("searchbox_input"));
        Thread.sleep(2000);
        searchbar.sendKeys("Wikipedia");
        Thread.sleep(2000);
        //searchbar.sendKeys(Keys.ENTER);
        WebElement searchbutton = driver.findElement(By.className("iconButton_size-20__Ql3lL"));
        Thread.sleep(2000);
        searchbutton.click();
        WebElement wikiLink = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));
        wikiLink.click();
        Thread.sleep(2000);
        WebElement wikiSearbBar = driver.findElement(By.id("searchInput"));
        wikiSearbBar.sendKeys("Nikola Tesla");
        WebElement wikiSearchbutton = driver.findElement(By.className("pure-button-primary-progressive"));
        wikiSearchbutton.click();

        // Prvi test
        String expextedURL = "https://en.wikipedia.org/wiki/Nikola_Tesla";
        Assert.assertEquals(driver.getCurrentUrl(), expextedURL);

        //String expextedTitle = "";
        //Assert.assertEquals(driver.getTitle(), expextedTitle);

        String pageHeaderExpected = "Nikola Tesla";
        WebElement pageHeader = driver.findElement(By.className("mw-page-title-main"));
        String actualPaheHeader = pageHeader.getText();
        Assert.assertEquals(actualPaheHeader, pageHeaderExpected);

        WebElement pageImage = driver.findElement(By.className("infobox-image"));
        Assert.assertTrue(pageImage.isDisplayed());


        WebElement image = pageImage.findElement(By.tagName("img"));
        String expectedAltImageText = "Head-and-shoulder photograph of a slender man with dark hair and moustache, dark suit and white-collar shirt";
        String actualAltImageText = image.getAttribute("alt");
        Assert.assertEquals(actualAltImageText, expectedAltImageText);

        // Na isti nacin mozemo da proverimo i src vrednost elementa

        String expectedSrcText = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/79/Tesla_circa_1890.jpeg/250px-Tesla_circa_1890.jpeg";
        String actualSrcText = image.getAttribute("src");
        Assert.assertEquals(actualSrcText, expectedSrcText);





    }
}
