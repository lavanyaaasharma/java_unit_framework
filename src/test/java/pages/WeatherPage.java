package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import org.openqa.selenium.By;
import java.util.List;

public class WeatherPage extends Form {
    private static final String NAME = "Weather Page";
    private final ITextBox searchField = AqualityServices.getElementFactory().getTextBox(By.cssSelector("input.picker-city__input"), "Search Field");

    public WeatherPage() {
        super(By.cssSelector("header.bn-header--weather"), NAME);
    }
    public boolean isDisplayed() {
        return searchField.state().isDisplayed();
    }
    public void typeCity(String city) {
        searchField.type(city);
    }
    public CityWeatherPage clickSecondSearchResult() {
        By resultsLocator = By.cssSelector("ul.asu li:not(.mnd):not(.asb) a");
        AqualityServices.getElementFactory()
                .getLabel(resultsLocator, "Search Results")
                .state().waitForDisplayed();
        List<ILink> results = AqualityServices.getElementFactory()
                .findElements(resultsLocator, ILink.class);
        results.get(1).click();
        return new CityWeatherPage();
    }
}
