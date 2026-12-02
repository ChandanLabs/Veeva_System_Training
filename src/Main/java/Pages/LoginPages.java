package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPages {
    WebDriver driver;
    public LoginPages(WebDriver driver) {
        this.driver = driver;
    }
    public void print(String name) {
        System.out.println(name);
    }

    public void display() {

        System.out.println("hello");
    }

    By userName = By.id("username");
    By userPass = By.id("passpowrd");
    By loginBtn = By.id("loginbtn");

    public void login(String username, String password) {
        driver.findElement(userName).sendKeys(username);
        driver.findElement(userPass).sendKeys(password);
        driver.findElement(loginBtn).click();
    }

}
