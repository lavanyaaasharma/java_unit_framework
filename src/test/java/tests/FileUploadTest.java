package tests;

import aquality.selenium.browser.AqualityServices;
import constants.MainPageNavigation;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataReader;

public class FileUploadTest extends BaseTest {
    private final String fileName = TestDataReader.getFileData().getUploadFile();
    private final String filePath = new java.io.File(TestDataReader.TEST_DATA_PATH + fileName).getAbsolutePath();

    @Test
    public void fileUploadTest() {
        mainPage.clickNavigationLink(MainPageNavigation.FILE_UPLOAD);
        AqualityServices.getBrowser().getDriver().findElement(By.id("file-upload")).sendKeys(filePath);
        AqualityServices.getBrowser().getDriver().findElement(By.id("file-submit")).click();
        String uploadedFileName = AqualityServices.getBrowser().getDriver().findElement(By.id("uploaded-files")).getText();
        Assert.assertEquals(uploadedFileName, fileName, "Uploaded file name is not correct");
    }
}
