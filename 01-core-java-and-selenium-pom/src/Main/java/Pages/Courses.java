package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Courses {
    WebDriver driver;

    public Courses(WebDriver driver) {
        this.driver = driver;
    }
    By OwlCode = By.linkText("Owl Code");
    By Courses = By.linkText("Courses");

    public void goTo_OwlCode() {
        driver.findElement(OwlCode).click();
    }

    public void goTo_Courses() {
        driver.findElement(Courses).click();
    }
}
