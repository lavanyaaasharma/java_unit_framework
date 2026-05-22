package tests;

import constants.MainPageNavigation;
import org.testng.Assert;
import pages.FileDownloadPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import utils.TestDataReader;
import java.io.File;
import static aquality.selenium.browser.AqualityServices.getBrowser;

public class FileDownloadTest extends BaseTest {
    private final FileDownloadPage fileDownloadPage = new FileDownloadPage();
    private final String fileName = TestDataReader.getFileData().getDownloadFile();
    private final String filePath = getBrowser().getDownloadDirectory() + File.separator + fileName;
    private final File downloadedFile = new File(filePath);

    @Test
    public void fileDownloadTest() {
        mainPage.clickNavigationLink(MainPageNavigation.FILE_DOWNLOAD);
        Assert.assertTrue(fileDownloadPage.isFileDownloadLinkDisplayed(fileName), "File link is not displayed");
        fileDownloadPage.clickFileDownloadLink(fileName);
        Assert.assertTrue(waitForFileToDownload(downloadedFile, 10), "File is not downloaded");
    }
    @AfterMethod
    public void deleteFile() {
        downloadedFile.delete();
    }
    private boolean waitForFileToDownload(File file, int timeoutSeconds) {
        long endTime = System.currentTimeMillis() + (timeoutSeconds * 1000L);
        while (System.currentTimeMillis() < endTime) {
            if (file.exists() && !file.getName().endsWith(".tmp") && file.length() > 0) {
                return true;
            }
        }
        return false;
    }
}
