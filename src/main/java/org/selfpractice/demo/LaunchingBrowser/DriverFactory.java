package org.selfpractice.demo.LaunchingBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    public static WebDriver initDriver(String browserName) {
        WebDriver driver;

        switch (browserName.toLowerCase().trim()) {
            case "chrome":
                ChromeOptions options = new ChromeOptions();
                // Corporate pipelines often require headless mode on Linux servers
                // options.addArguments("--headless=new"); 
                driver = new ChromeDriver(options);
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        driver.manage().window().maximize();
        return driver;
    }
}

