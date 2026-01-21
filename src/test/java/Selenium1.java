import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.xml.transform.Source;

public class Selenium1 {
    public static void main(String[] args){
        WebDriverManager.chromedriver().setup();
        //u ovoj komandi postavljam driver

        WebDriver driver = new ChromeDriver();

        //driver.get("https://www.google.com");
        driver.navigate().to("https://www.google.com");
        driver.manage().window().maximize();

        System.out.println("TRENUTNI URL");
        System.out.println(driver.getCurrentUrl());
        driver.navigate().to("https://www.youtube.com");
        System.out.println("TRENUTNI URL");

        System.out.println(driver.getCurrentUrl());
        driver.navigate().back();

        driver.navigate().forward();
        driver.navigate().refresh();
        driver.navigate().to("https://app.slack.com/");
        System.out.println("TRENUTNI URL");

        System.out.println(driver.getCurrentUrl());
        driver.navigate().back();
        driver.navigate().to("https://www.google.com");
        System.out.println("TRENUTNI URL");

        System.out.println(driver.getCurrentUrl());


        driver.quit();


    }
}
