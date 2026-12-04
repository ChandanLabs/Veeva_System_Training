package com.mayaportal.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MayaPortalLogin {
    WebDriver driver;

    public MayaPortalLogin(WebDriver driver) {
        this.driver = driver;
    }

    By userName = By.xpath("//input[@name='roll_no']");
    By userPassword = By.xpath("//input[@name='password']");
    By btn = By.xpath("//button[@type='submit']");

    public void setUserName(String username) {
        driver.findElement(userName).sendKeys(username);
    }

    public void setUserPassword(String password) {
        driver.findElement(userPassword).sendKeys(password);
    }

    public void Onclick() {
        driver.findElement(btn).click();
    }
}
