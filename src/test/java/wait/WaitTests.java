package wait;

import base.BaseTests;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.beans.Visibility;

import static org.testng.Assert.assertEquals;


public class WaitTests extends BaseTests {

    @Test
    public void testWaitUntilHidden(){
        var loadingPage = homePage.clickDynamicLoading().clickExample1();
        loadingPage.clickStart();
        assertEquals(loadingPage.getLoadedText(), "Hello World!", "Loaded text message incorrect");

    }

    @Test
    public void testUntilVisibile(){
        var example2Page = homePage.clickDynamicLoading().clickExample2();
        example2Page.clickStart2();
        assertEquals(example2Page.getLoadedMessage2(), "Hello World!", "Example 2 message not correct");
    }
}
