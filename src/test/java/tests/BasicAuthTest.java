package tests;

import aquality.selenium.browser.AqualityServices;
import models.EnvData;
import org.testng.Assert;
import pages.BasicAuthPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.EnvDataReader;

public class BasicAuthTest extends BaseTest {
    private final BasicAuthPage basicAuthPage = new BasicAuthPage();

    @BeforeMethod
    public void auth() {
        EnvData envData = EnvDataReader.getEnvData();
        var url = envData.getProtocol() + "://admin:admin@" + envData.getDomain() + "/basic_auth"; AqualityServices.getBrowser().goTo(url);
    }

    @Test
    public void basicAuthTest() {
        Assert.assertTrue(basicAuthPage.isSuccessMsgDisplayed(), "Success message is not displayed");
    }
}
