package com.qa.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement waitForElementVisibility(By Locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(Locator));
    }

    public void click(By Locator) {
        WebElement element = waitForElementVisibility(Locator);
        element.click();
    }

    public boolean enabled(By Locator) {
        WebElement element = waitForElementVisibility(Locator);
        return element.isEnabled();
    }

    protected void sendText(By Locator, String text) {
        WebElement element = waitForElementVisibility(Locator);
        element.clear();
        element.sendKeys(text);

    }

    public String getText(By Locator) {
        WebElement element = waitForElementVisibility(Locator);
        return element.getText();
    }


}
