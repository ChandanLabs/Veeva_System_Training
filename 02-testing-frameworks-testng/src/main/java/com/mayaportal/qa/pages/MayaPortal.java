package com.mayaportal.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MayaPortal {
    WebDriver driver;

    public MayaPortal(WebDriver driver) {
        this.driver = driver;
    }
    By find_login_btn = By.linkText("Login");

    public void performLogin() {
        driver.findElement(find_login_btn).click();
    }
}
