import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");


        Thread.sleep(4000);
        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("Wikipedia");
        Thread.sleep(4000);
        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/div[3]/main/div[2]/ol[1]/li/div[1]/div/div[2]/div/div/div/div/div[5]/div/div/div[1]/div/h2/a")).click();
        Thread.sleep(5000);
        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(1));
        driver.findElement(By.xpath("//*[@id=\"searchInput\"]")).sendKeys("Nikola Tesla");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"searchInput\"]")).sendKeys(Keys.ENTER);

        driver.switchTo().window(listaTabova.get(0));
        driver.close();
        Thread.sleep(3000);
        driver.quit();

    }
}
