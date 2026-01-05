package com.DemoQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class dynamicPropertiesPage {
    WebDriver driver;

    public dynamicPropertiesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "enableAfter")
    WebElement enableAfterBtn;

    @FindBy(id = "visibleAfter")
    WebElement visibleAfter;

    public boolean isEnableAfterDisplayed() { return enableAfterBtn.isDisplayed(); }
    public boolean isVisibleAfterDisplayed() { return visibleAfter.isDisplayed(); }
}

