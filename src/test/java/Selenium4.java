import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.AbstractDriverOptions;

import java.security.Key;

public class Selenium4 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https:www.DuckDuckGo.com/");

        //driver.findElement(By.xpath("https://www.youtube.com/watch?v=ViuIbTGKI_o&list=RDViuIbTGKI_o&start_radio=1")).sendKeys("Wikipedia");
        //driver.findElement((By.xpath("https://www.youtube.com/watch?v=ViuIbTGKI_o&list=RDViuIbTGKI_o&start_radio=1"))).sendKeys(Keys.ENTER);


        WebElement searchBox = driver.findElement(By.id("searchbox_input"));
        searchBox.sendKeys("Wikipedia");

        //CSS lokator  tag[atribut='vrednost]
        //WebElement primerKakoNapravitiCssLokator = driver.findElement(By.cssSelector("button[type='submit')"));

        //WebElement primerKakoNapravitiCSSOdKlase = driver.findElement(By.className("searchbox_input"));


        Thread.sleep(3000);
        WebElement searchButton = driver.findElement(By.className("iconButton_button__A_Uiu.searchbox_searchButton__LxebD"));
        //searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        WebElement wikipediaButton = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));



        //KAKO TRAZIMO LOKATORE

        // ID - jedinstven i stabilan
        // Name - posle ID-a najstabilniji i moze biti jedinstven
        // Class
        // CSS selector
        // Link Text - retko se pojavljuje i mora na elementu da postoji tekst u href tagu
        // Tag - koristi se kod pretrage webelementa unutar drugog webelementa
        // Relative xpath - Skracena verzija absolute xpath - dajemo input sa kojom putanjom se zavrsava xpath
        // Absolute xpath - Najnestabilniji jer vrsi pretragu od pocetka i svaka promena u html-u moze da poremeti pretragu




    }
}
