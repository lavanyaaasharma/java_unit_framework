package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import constants.LocatorConstants;
import org.openqa.selenium.By;

public class DynamicControlsPage extends Form {

    private final IButton enableBtn = AqualityServices.getElementFactory().getButton(By.xpath("//button[contains(text(),'Enable')]"), "Enable Button");

    private final ITextBox inputField = AqualityServices.getElementFactory().getTextBox(By.xpath("//input[@type='text']"), "Input Field");

    public DynamicControlsPage() {
        super(By.xpath(String.format(LocatorConstants.PRECISE_TEXT_XPATH, "Dynamic Controls")), "Dynamic Controls Page");
    }
    public void clickEnableBtn() {
        enableBtn.click();
        AqualityServices.getConditionalWait().waitFor(() ->
                isInputEnabled(), "Waiting for input to be enabled");
    }
    public boolean isInputEnabled() {
        return inputField.state().isEnabled();
    }
    public void typeText(String text) {
        inputField.clearAndType(text);
    }
    public String getInputText() {
        return inputField.getValue();
    }
}