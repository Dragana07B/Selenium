import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak4 {
    public static void main(String[] args) throws InterruptedException {
        //Zadatak 4
//Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"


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









    }

}
