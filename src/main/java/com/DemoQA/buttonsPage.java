package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class buttonsPage {
    WebDriver driver;
    Actions actions;

    public buttonsPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "doubleClickBtn")
    WebElement doubleClickBtn;

    @FindBy(id = "rightClickBtn")
    WebElement rightClickBtn;

    @FindBy(xpath = "//button[text()='Click Me']")
    WebElement clickMeBtn;

    @FindBy(id = "doubleClickMessage")
    WebElement doubleClickMessage;

    @FindBy(id = "rightClickMessage")
    WebElement rightClickMessage;

    @FindBy(id = "dynamicClickMessage")
    WebElement clickMeMessage;

    public void doubleClick() {
        actions.doubleClick(doubleClickBtn).perform();
    }

    public void rightClick() {
        actions.contextClick(rightClickBtn).perform();
    }

    public void clickMe() {
        clickMeBtn.click();
    }

    public String getDoubleClickMessage() { return doubleClickMessage.getText(); }
    public String getRightClickMessage() { return rightClickMessage.getText(); }
    public String getClickMeMessage() { return clickMeMessage.getText(); }
}

