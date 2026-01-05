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

public class radioButtonTest {

    base b = new base();
    WebDriver driver;
    radioButtonPage radioPage;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        pro.load(new FileInputStream(configPath));
        String url = pro.getProperty("radio.url", "https://demoqa.com/radio-button");
        driver.get(url);
        radioPage = new radioButtonPage(driver);
    }

    @Test
    public void testYesRadio() {
        radioPage.clickYes();
        Assert.assertTrue(radioPage.getResultText().toLowerCase().contains("yes"));
    }

    @Test
    public void testImpressiveRadio() {
        radioPage.clickImpressive();
        Assert.assertTrue(radioPage.getResultText().toLowerCase().contains("impressive"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}

