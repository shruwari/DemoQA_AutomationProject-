package com.DemoQA;

import Base.base;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class buttonsTest {

    base b = new base();
    WebDriver driver;
    buttonsPage buttonsPage;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        pro.load(new FileInputStream(configPath));
        String url = pro.getProperty("buttons.url", "https://demoqa.com/buttons");
        driver.get(url);
        buttonsPage = new buttonsPage(driver);
    }

    @Test
    public void testDoubleClick() {
        buttonsPage.doubleClick();
        Assert.assertTrue(buttonsPage.getDoubleClickMessage().toLowerCase().contains("double click"));
    }

    @Test
    public void testRightClick() {
        buttonsPage.rightClick();
        Assert.assertTrue(buttonsPage.getRightClickMessage().toLowerCase().contains("right click"));
    }

    @Test
    public void testClickMe() {
        buttonsPage.clickMe();
        Assert.assertTrue(buttonsPage.getClickMeMessage().toLowerCase().contains("dynamic click"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}

