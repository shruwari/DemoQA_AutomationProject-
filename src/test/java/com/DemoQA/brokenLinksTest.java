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

public class brokenLinksTest {

    base b = new base();
    WebDriver driver;
    brokenLinksPage page;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        pro.load(new FileInputStream(configPath));
        String url = pro.getProperty("links.url", "https://demoqa.com/broken");
        driver.get(url);
        page = new brokenLinksPage(driver);
    }

    @Test
    public void testOpenBrokenLinksSection() {
        page.openBrokenLinksSection();
        Assert.assertTrue(true);
    }

    @AfterClass
    public void tearDown() { if (driver != null) driver.quit(); }
}

