package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import org.openqa.selenium.By;

public class PrintableCalendarPage extends Form {

    private static final String NAME = "Printable Calendar Page";

    private final ILink monthlyTab = AqualityServices.getElementFactory()
            .getLink(By.linkText("Monthly"), "Monthly Tab");

    private final IButton downloadPdfButton = AqualityServices.getElementFactory()
            .getButton(By.cssSelector("button.form-submit"),
                    "Download PDF Calendar Button");

    public PrintableCalendarPage() {
        super(By.xpath(String.format(LocatorConstants.PRECISE_TEXT_XPATH,
                "Create Printable Calendar (PDF)")), NAME);
    }

    public void clickMonthly() {
        monthlyTab.click();
    }

    public void clickDownloadPdfCalendar() {
        downloadPdfButton.click();
    }
}