package org.selfpractice.demo.LaunchingBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriver;

import static org.testng.reporters.jq.BasePanel.C;

public class Brave {
    public static void main(String args[]) {
        System.setProperty("webdriver.chrome.driver", "\"C:\\ProgramData\\Microsoft\\Windows\\Start Menu\\Programs\\Brave.lnk\"");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe\\");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://google.com");
        driver.manage().window().fullscreen();
        driver.quit();
    }
}
