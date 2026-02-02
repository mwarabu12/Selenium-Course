package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InfiniteScrollPage {
    private WebDriver driver;
    By textBlocks = By.cssSelector(".jscroll-added p");

    public InfiniteScrollPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Scroll until paragraph with index specified is in view
     *
     * @param index 1-based
     */
    public void scrollToParagraph(int index) {
        String script = "window.scrollTo(0, document.body.scrollHeight)";
        var jsExecutor = (JavascriptExecutor) driver;

        int attempts = 0;
        while (getNumberOfParagraphsPresent() < index && attempts < 10) {
            jsExecutor.executeScript(script);
            try {
                Thread.sleep(1000); // wait for content to load after 1 second so paragraphs will apear
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Paragraphs found: " + getNumberOfParagraphsPresent());
            attempts++;
        }
    }



    private int getNumberOfParagraphsPresent() {
        return driver.findElements(textBlocks).size();
    }
}



