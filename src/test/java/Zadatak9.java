import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.build.Plugin;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Zadatak9 {

        WebDriver driver;
        WebDriverWait wait;
    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver.navigate().to("https://demoqa.com/");

        //skrol do elemenata
        WebElement element = driver.findElement(By.className("card-body"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        //klik na element
        List<WebElement> listOfButtons = driver.findElements(By.className("card-body"));
        for (int i = 0; i < listOfButtons.size(); i++) {
            if (listOfButtons.get(i).getText().equals("Elements")) {
                listOfButtons.get(i).click();
                break;
            }
        }
        //klik na web tables
        List<WebElement> listOfmenu = driver.findElements(By.cssSelector(".btn.btn-light "));
        for (int i = 0; i < listOfmenu.size(); i++) {
            if (listOfmenu.get(i).getText().equals("Web Tables")) {
                listOfmenu.get(i).click();
                break;
            }
        }
        // klik na add dugme
        WebElement addButton = driver.findElement(By.id("addNewRecordButton"));
        addButton.click();
    }

    @Test
    public void TestAdd1Form(){
        WebElement firstNameField = driver.findElement(By.id("firstName"));
        WebElement lastnameField = driver.findElement(By.id("lastName"));
        WebElement eMailField = driver.findElement(By.id("userEmail"));
        WebElement ageField = driver.findElement(By.id("age"));
        WebElement salaryField = driver.findElement(By.id("salary"));
        WebElement departmentField = driver.findElement(By.id("department"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String firstName = "A";
        String lastName = "Aa";
        String email = "a@a.com";
        String age = "20";
        String salary = "600";
        String departmant = "AaA";

        firstNameField.sendKeys(firstName);
        lastnameField.sendKeys(lastName);
        eMailField.sendKeys(email);
        ageField.sendKeys(age);
        salaryField.sendKeys(salary);
        departmentField.sendKeys(departmant);
        submitButton.click();


    }

    @Test
    public void TestAdd3Form(){
        WebElement firstNameField = driver.findElement(By.id("firstName"));
        WebElement lastnameField = driver.findElement(By.id("lastName"));
        WebElement eMailField = driver.findElement(By.id("userEmail"));
        WebElement ageField = driver.findElement(By.id("age"));
        WebElement salaryField = driver.findElement(By.id("salary"));
        WebElement departmentField = driver.findElement(By.id("department"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String firstName = "B";
        String lastName = "Bb";
        String email = "b@b.com";
        String age = "20";
        String salary = "600";
        String departmant = "BbB";

        firstNameField.sendKeys(firstName);
        lastnameField.sendKeys(lastName);
        eMailField.sendKeys(email);
        ageField.sendKeys(age);
        salaryField.sendKeys(salary);
        departmentField.sendKeys(departmant);
        submitButton.click();


    }












}
