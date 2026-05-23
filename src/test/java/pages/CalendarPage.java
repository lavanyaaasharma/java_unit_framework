package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.IComboBox;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import org.openqa.selenium.By;

public class CalendarPage extends Form {

    private static final String NAME = "Calendar Page";

    private final IComboBox countryDropdown = AqualityServices.getElementFactory()
            .getComboBox(By.id("sf_country"), "Country Dropdown");

    private final IButton showButton = AqualityServices.getElementFactory()
            .getButton(By.cssSelector("input[title='Show the calendar']"), "Show Button");

    private final ILink printableCalendarLink = AqualityServices.getElementFactory()
            .getLink(By.linkText("Printable Calendar (PDF)"), "Printable Calendar PDF Link");

    public CalendarPage() {
        super(By.xpath(String.format(LocatorConstants.PRECISE_TEXT_XPATH, "Calendar")), NAME);
    }

    public void selectCountry(String countryName) {
        countryDropdown.selectByText(countryName);
    }

    public void clickShow() {
        showButton.click();
    }

    public void clickPrintableCalendarPdf() {
        AqualityServices.getBrowser().executeScript("arguments[0].scrollIntoView(true);", printableCalendarLink.getElement());
        AqualityServices.getBrowser().executeScript("window.scrollBy(0, -150);");
        printableCalendarLink.click();
    }
}
