package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By userName = By.id("user-name");
    By passWord = By.id("password");
    public final By btn = By.id("login-button");
    By error = By.xpath("//h3[@data-test='error']");

    private void enterUserName(String username) {
        sendText(userName, username);

    }

    private void enterPassword(String password) {
        sendText(passWord, password);
    }

    private void clickLogin() {
        click(btn);
    }

    public String getError() {
        return getText(error);
    }


    public InventoryPage login(String username, String password) {
        enterUserName(username);
        enterPassword(password);
        clickLogin();

        return new InventoryPage(driver);
    }
}
