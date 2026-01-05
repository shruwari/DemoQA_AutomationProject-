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

public class textBoxTest {

    base b = new base();
    WebDriver driver;
    textBoxPage textBox;
    Properties pro;

    @BeforeClass
    public void setUp() throws IOException {
        driver = b.initializeBrowser();
        // load properties to get the URL
        pro = new Properties();
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        FileInputStream fis = new FileInputStream(configPath);
        pro.load(fis);

        String url = pro.getProperty("base.url", "https://demoqa.com/text-box");
        driver.get(url);

        textBox = new textBoxPage(driver);
    }

    @Test
    public void testFillAndSubmitTextBox() {
        String name = "John Doe";
        String email = "john.doe@example.com";
        String currentAddr = "123 Main St";
        String permanentAddr = "456 Elm St";

        textBox.submitForm(name, email, currentAddr, permanentAddr);

        // The outputs on the demo page show like "Name:John Doe" so we assert contains
        Assert.assertTrue(textBox.getNameOutput().contains(name), "Name output should contain the entered name");
        Assert.assertTrue(textBox.getEmailOutput().contains(email), "Email output should contain the entered email");
        Assert.assertTrue(textBox.getCurrentAddressOutput().contains(currentAddr), "Current address output should contain the entered current address");
        Assert.assertTrue(textBox.getPermanentAddressOutput().contains(permanentAddr), "Permanent address output should contain the entered permanent address");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
