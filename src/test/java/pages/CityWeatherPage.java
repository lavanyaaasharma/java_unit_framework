package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class CityWeatherPage extends Form {

    private static final String NAME = "City Weather Page";

    private final ILabel headline = AqualityServices.getElementFactory()
            .getLabel(By.cssSelector("h1"), "City Weather Headline");

    private final ILabel temperature = AqualityServices.getElementFactory()
            .getLabel(By.cssSelector("div#qlook div.h2"), "Temperature Label");

    private final ILink settingsIcon = AqualityServices.getElementFactory()
            .getLink(By.cssSelector("a#set-f"), "Settings Icon");

    public CityWeatherPage() {
        super(By.cssSelector("h1"), NAME);
    }

    public String getHeadlineText() {
        return headline.getText();
    }

    public String getTemperatureText() {
        return temperature.getText();
    }

    public ChangeUnitsPopup clickSettingsIcon() {
        AqualityServices.getBrowser().executeScript(
                "arguments[0].scrollIntoView(true);", settingsIcon.getElement());
        AqualityServices.getBrowser().executeScript(
                "window.scrollBy(0, -150);");
        AqualityServices.getBrowser().executeScript(
                "arguments[0].click();", settingsIcon.getElement());
        ChangeUnitsPopup popup = new ChangeUnitsPopup();
        popup.state().waitForDisplayed();
        return popup;
    }
}