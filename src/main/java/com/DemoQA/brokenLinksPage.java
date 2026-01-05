package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class brokenLinksPage {
    WebDriver driver;

    public brokenLinksPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Broken Links - Images']")
    WebElement brokenLinksSection;

    public void openBrokenLinksSection() { brokenLinksSection.click(); }
}

