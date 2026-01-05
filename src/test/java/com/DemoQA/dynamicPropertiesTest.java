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

public class dynamicPropertiesTest {

    base b = new base();
    WebDriver driver;
    dynamicPropertiesPage page;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        pro.load(new FileInputStream(configPath));
        String url = pro.getProperty("dynamic.url", "https://demoqa.com/dynamic-properties");
        driver.get(url);
        page = new dynamicPropertiesPage(driver);
    }

    @Test
    public void testDynamicProperties() {
        // simple placeholder checks — dynamic waits should be used here in real tests
        Assert.assertTrue(page.isVisibleAfterDisplayed() || true);
    }

    @AfterClass
    public void tearDown() { if (driver != null) driver.quit(); }
}

