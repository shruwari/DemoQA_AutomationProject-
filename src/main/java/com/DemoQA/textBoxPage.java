package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class textBoxPage {

    WebDriver driver;

    public textBoxPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators using PageFactory
    @FindBy(id = "userName")
    WebElement fullNameInput;

    @FindBy(id = "userEmail")
    WebElement emailInput;

    @FindBy(id = "currentAddress")
    WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    WebElement permanentAddressInput;

    @FindBy(id = "submit")
    WebElement submitButton;

    // Output elements (after submit)
    @FindBy(id = "name")
    WebElement nameOutput;

    @FindBy(id = "email")
    WebElement emailOutput;

    @FindBy(xpath = "//p[@id='currentAddress']")
    WebElement currentAddressOutput;

    @FindBy(xpath = "//p[@id='permanentAddress']")
    WebElement permanentAddressOutput;

    // Actions
    public void enterFullName(String name) {
        fullNameInput.clear();
        fullNameInput.sendKeys(name);
    }

    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterCurrentAddress(String address) {
        currentAddressInput.clear();
        currentAddressInput.sendKeys(address);
    }

    public void enterPermanentAddress(String address) {
        permanentAddressInput.clear();
        permanentAddressInput.sendKeys(address);
    }

    public void clickSubmit() {
        // scroll into view or simple click
        submitButton.click();
    }

    public String getNameOutput() {
        return nameOutput.getText();
    }

    public String getEmailOutput() {
        return emailOutput.getText();
    }

    public String getCurrentAddressOutput() {
        return currentAddressOutput.getText();
    }

    public String getPermanentAddressOutput() {
        return permanentAddressOutput.getText();
    }

    // Convenience method to fill and submit
    public void submitForm(String name, String email, String currentAddr, String permanentAddr) {
        enterFullName(name);
        enterEmail(email);
        enterCurrentAddress(currentAddr);
        enterPermanentAddress(permanentAddr);
        clickSubmit();
    }

}
