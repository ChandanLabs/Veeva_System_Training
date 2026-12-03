package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PerformLoginOnPage {
    WebDriver driver;
    public PerformLoginOnPage(WebDriver driver) {
        this.driver = driver;
    }

    By user_name = By.name("roll_no");
    By user_pass = By.name("password");
    By btn_click = By.xpath("//button[@type='submit']");

    public void PassUserName(String username) {
        driver.findElement(user_name).sendKeys(username);
    }

    public void PassUserPassword(String password) {
        driver.findElement(user_pass).sendKeys(password);
    }

    public void PerformUserClick() {
        driver.findElement(btn_click).click();
    }


}
