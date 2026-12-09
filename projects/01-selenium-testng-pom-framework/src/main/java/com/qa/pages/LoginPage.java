package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    protected LoginPage(WebDriver driver) {
        super(driver);
    }

    By userName = By.id("username");
    By passWord = By.id("password");
    By btn = By.id("login-button");

    public void enterUserName(String username) {
        sendText(userName, username);

    }

    public void enterPassword(String password) {
        sendText(passWord, password);
    }

    public void clickLogin() {
        click(btn);
    }

    public InventoryPage loginAsValidUser(String username, String password) {
        enterUserName(username);
        enterPassword(password);
        clickLogin();

        return new InventoryPage(driver);
    }
}
