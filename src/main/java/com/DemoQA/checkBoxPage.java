package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class checkBoxPage {
    WebDriver driver;
    WebDriverWait wait;

    // Correct constructor
    public checkBoxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Expand Home checkbox
    @SuppressWarnings("unused")
    @FindBy(xpath = "//button[@title='Toggle']")
    private WebElement homeExpandButton;

    // Desktop checkbox
    @SuppressWarnings("unused")
    @FindBy(xpath = "//span[text()='Desktop']/preceding-sibling::span[@class='rct-checkbox']")
    private WebElement desktopCheckbox;

    // Documents checkbox
    @SuppressWarnings("unused")
    @FindBy(xpath = "//span[text()='Documents']/preceding-sibling::span[@class='rct-checkbox']")
    private WebElement documentsCheckbox;

    // Result text after selection
    @SuppressWarnings("unused")
    @FindBy(id = "result")
    private WebElement resultText;

    // Common method to click expand
    public void expandHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeExpandButton)).click();
    }

    // Select Desktop checkbox
    public void selectDesktopCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(desktopCheckbox)).click();
    }

    // Select Documents checkbox
    public void selectDocumentsCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(documentsCheckbox)).click();
    }

    // Get result text
    public String getResultText() {
        return resultText.getText();
    }
}
