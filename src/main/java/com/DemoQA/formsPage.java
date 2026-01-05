package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class formsPage {
    WebDriver driver;

    public formsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "firstName")
    WebElement firstNameInput;

    @FindBy(id = "lastName")
    WebElement lastNameInput;

    @FindBy(id = "userEmail")
    WebElement emailInput;

    @FindBy(id = "submit")
    WebElement submitBtn;

    public void enterFirstName(String name) { firstNameInput.clear(); firstNameInput.sendKeys(name); }
    public void enterLastName(String name) { lastNameInput.clear(); lastNameInput.sendKeys(name); }
    public void enterEmail(String email) { emailInput.clear(); emailInput.sendKeys(email); }
    public void clickSubmit() { submitBtn.click(); }
}

