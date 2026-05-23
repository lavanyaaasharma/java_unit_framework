package tests;

import aquality.selenium.browser.AqualityServices;
import constants.MainPageNavigation;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ChangeUnitsPopup;
import pages.CityWeatherPage;
import pages.WeatherPage;

public class WeatherTest extends BaseTest {

    private static final String CITY = "New York";
    private static final String FAHRENHEIT = "°Fahrenheit";

    @Test(description = "Search city and change temperature unit to Fahrenheit")
    public void searchCityAndChangeTemperatureUnit() {
        mainPage.clickNavigationLink(MainPageNavigation.WEATHER);
        WeatherPage weatherPage = new WeatherPage();
        Assert.assertTrue(weatherPage.isDisplayed(), "Weather Page is not displayed.");

        weatherPage.typeCity(CITY);
        CityWeatherPage cityWeatherPage = weatherPage.clickSecondSearchResult();

        Assert.assertTrue(cityWeatherPage.getHeadlineText().contains(CITY), "Headline does not contain: " + CITY);
        Assert.assertTrue(cityWeatherPage.getTemperatureText().contains("°C"), "Temperature is not in Celsius.");

        ChangeUnitsPopup changeUnitsPopup = cityWeatherPage.clickSettingsIcon();
        Assert.assertTrue(changeUnitsPopup.isDisplayed(), "Change Units for Weather Popup is not displayed.");

        changeUnitsPopup.selectTemperatureUnit(FAHRENHEIT);
        changeUnitsPopup.clickSave();

        AqualityServices.getBrowser().getDriver().navigate().refresh();
        AqualityServices.getBrowser().waitForPageToLoad();

        CityWeatherPage updatedPage = new CityWeatherPage();
        String tempText = updatedPage.getTemperatureText();
        System.out.println("Temperature text: " + tempText);
        Assert.assertTrue(tempText.contains("°F"), "Temperature is not in Fahrenheit. Actual: " + tempText);

    }
}