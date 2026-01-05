package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class linksPage {
    WebDriver driver;

    public linksPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "simpleLink")
    WebElement simpleLink;

    @FindBy(id = "dynamicLink")
    WebElement dynamicLink;

    public void clickSimpleLink() { simpleLink.click(); }
    public void clickDynamicLink() { dynamicLink.click(); }
}

