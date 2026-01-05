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

public class checkBoxTest {

    base b = new base();
    WebDriver driver;
    checkBoxPage checkBoxPage;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();

        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        FileInputStream fis = new FileInputStream(configPath);
        pro.load(fis);

        // If the config points at a specific page, use that; otherwise navigate to checkbox page
        String url = pro.getProperty("checkbox.url", "https://demoqa.com/checkbox");
        driver.get(url);

        checkBoxPage = new checkBoxPage(driver);
    }

    @Test
    public void verifyDesktopCheckboxSelection() {
        checkBoxPage.expandHome();
        checkBoxPage.selectDesktopCheckbox();

        String result = checkBoxPage.getResultText();
        Assert.assertTrue(result.toLowerCase().contains("desktop"),
                "Desktop checkbox selection failed");
    }

    @Test
    public void verifyDocumentsCheckboxSelection() {
        checkBoxPage.expandHome();
        checkBoxPage.selectDocumentsCheckbox();

        String result = checkBoxPage.getResultText();
        Assert.assertTrue(result.toLowerCase().contains("documents"),
                "Documents checkbox selection failed");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}