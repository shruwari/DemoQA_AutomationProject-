package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class base {

    // WebDriver instance shared by tests
    public WebDriver driver;

    public WebDriver initializeBrowser() throws IOException {
        Properties pro = new Properties();
        // use project-relative path to config.properties so it works across machines
        String configPath = System.getProperty("user.dir") + "\\src\\main\\java\\config\\config.properties";
        FileInputStream fis = new FileInputStream(configPath);
        pro.load(fis);

        String browserName = pro.getProperty("browser", "chrome").trim();
        String implicitWait = pro.getProperty("implicit.wait", "10");

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            // default to Chrome
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        // configure timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicitWait)));
        driver.manage().window().maximize();

        return driver;
    }

}
