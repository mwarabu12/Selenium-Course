package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class KeyPressesPage {

    private WebDriver driver;
    private By inputField = By.xpath("//input[@id='target']");
    private By resultText = By.id("result");

    public KeyPressesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterText(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(inputField));
        driver.findElement(inputField).sendKeys(text);
    }

    public void enterpI() {
        enterText(Keys.chord(Keys.ALT, "p") + "=3.14");
    }

    public String getResult() {
        return driver.findElement(resultText).getText();
    }
}
