package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class uploadDownloadPage {
    WebDriver driver;

    public uploadDownloadPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "uploadFile")
    WebElement uploadInput;

    @FindBy(id = "downloadButton")
    WebElement downloadButton;

    public void uploadFile(String path) { uploadInput.sendKeys(path); }
    public void clickDownload() { downloadButton.click(); }
}

