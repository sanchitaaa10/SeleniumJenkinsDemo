
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

    WebDriver driver;

    @BeforeEach
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1366,768");

        driver = new ChromeDriver(options);
    }

    @Test
    public void testLogin() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            wait.until(ExpectedConditions.urlContains("inventory.html"));

            String actualTitle =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                                    By.className("title")))
                            .getText();

            assertEquals("Products", actualTitle);

            System.out.println("Login Test Passed!");

        } catch (TimeoutException e) {

            System.out.println("Login did not reach Products page.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page content: " +
                    driver.findElement(By.tagName("body")).getText());

            throw e;
        }
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
