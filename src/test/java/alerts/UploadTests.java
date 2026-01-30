package alerts;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class UploadTests extends BaseTests {

    @Test
    public void testFileUpload() {
        var uploadPage = homePage.clickFileUpload();

        String filePath = "C:\\Users\\ericm\\OneDrive\\Desktop\\TG\\QA\\Automation\\Selenium-Course\\resources\\Aimable Kech.png";

        uploadPage.uploadFile(filePath);

        assertEquals(uploadPage.getUploadedFiles(), "Aimable Kech.png", "Uploaded file incorrect");
    }
}