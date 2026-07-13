package com.nopcommerce.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected Properties config;

    @BeforeMethod
    public void setUp() {
        loadConfig();
        String browser = config.getProperty("browser");
        boolean headless = Boolean.parseBoolean(config.getProperty("headless"));
        boolean remote = Boolean.parseBoolean(System.getProperty("remote", config.getProperty("remote", "false")));
        String hubUrl = config.getProperty("hubUrl", "http://127.0.0.1:4444/");

        try {
            if (remote) {
                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);
                if (headless) options.addArguments("--headless=new");
                driver.set(new RemoteWebDriver(new URL(hubUrl), options));
            } else {
                if (browser.equalsIgnoreCase("chrome")) {
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);
                    if (headless) options.addArguments("--headless=new");
                    driver.set(new ChromeDriver(options));
                } else if (browser.equalsIgnoreCase("firefox")) {
                    WebDriverManager.firefoxdriver().setup();
                    driver.set(new FirefoxDriver());
                } else if (browser.equalsIgnoreCase("edge")) {
                    WebDriverManager.edgedriver().setup();
                    driver.set(new EdgeDriver());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("WebDriver successfully connected to Grid! Navigating to base URL...");
        
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().get(config.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    public WebDriver getDriver() {
        return driver.get();
    }

    private void loadConfig() {
        config = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            config.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
