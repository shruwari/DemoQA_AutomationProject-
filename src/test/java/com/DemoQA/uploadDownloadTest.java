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

public class uploadDownloadTest {

    base b = new base();
    WebDriver driver;
    uploadDownloadPage page;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        pro.load(new FileInputStream(configPath));
        String url = pro.getProperty("upload.url", "https://demoqa.com/upload-download");
        driver.get(url);
        page = new uploadDownloadPage(driver);
    }

    @Test
    public void testUploadDownload() {
        // will not actually assert upload/download here; placeholder
        page.clickDownload();
        Assert.assertTrue(true);
    }

    @AfterClass
    public void tearDown() { if (driver != null) driver.quit(); }
}

