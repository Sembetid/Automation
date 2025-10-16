import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumTest {
    //Locators:
    static By Username = new By.ByXPath("//input[@id='user-name']");
    static By Password = new By.ByXPath("//input[@id='password']");
    static By Login_BTS = new By.ByXPath("//input[@id='login-button']");
    public static void main(String[] args) {
        // Set path to chromedriver
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

            driver.get("https://www.saucedemo.com/");
            System.out.println("Page title: " + driver.getTitle());

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Maximize window
        driver.manage().window().maximize();

        //Case-1: Login
        WebElement userField = driver.findElement(Username);
        userField.sendKeys("standard_user");
        WebElement PassField = driver.findElement(Password);
        PassField.sendKeys("secret_sauce");
        WebElement Button = driver.findElement(Login_BTS);
        Button.click();
    }
}
