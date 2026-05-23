package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.IComboBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class ChangeUnitsPopup extends Form {

    private static final String NAME = "Change Units for Weather Popup";

    private final IComboBox temperatureDropdown = AqualityServices.getElementFactory()
            .getComboBox(By.cssSelector("select#fut"), "Temperature Dropdown");

    private final IButton saveButton = AqualityServices.getElementFactory()
            .getButton(By.cssSelector("button#tzq_save"), "Save Button");

    public ChangeUnitsPopup() {
        super(By.cssSelector("div.modal-dialog"), NAME);
    }

    public boolean isDisplayed() {
        return state().isDisplayed();
    }
    public void selectTemperatureUnit(String unit) {
        temperatureDropdown.selectByValue("2");
    }
    public void clickSave() {
        saveButton.click();
    }
}