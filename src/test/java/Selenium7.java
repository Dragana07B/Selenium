import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium7 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");



        Cookie cookies = new Cookie("wordpress_logged_in","dwlagana%7C1858355681%7CVjLLGaXOCr5ETI5a1csgk8tZrEDj4vsYJtBmyjRk8MZ%7Ce5073a33f50d0372f264c0e99496e6cc95c5e907ba04c209e907edabb94f69f3");
        driver.manage().addCookie(cookies);
        driver.navigate().refresh();


        driver.manage().deleteAllCookies();
       // driver.quit();




    }
}
