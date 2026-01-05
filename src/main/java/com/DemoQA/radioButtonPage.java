package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class radioButtonPage {
    WebDriver driver;

    public radioButtonPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "yesRadio")
    WebElement yesRadio;

    @FindBy(id = "impressiveRadio")
    WebElement impressiveRadio;

    @FindBy(className = "text-success")
    WebElement resultText;

    public void clickYes() {
        yesRadio.click();
    }

    public void clickImpressive() {
        impressiveRadio.click();
    }

    public String getResultText() {
        return resultText.getText();
    }
}

