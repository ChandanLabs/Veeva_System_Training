package org.selfpractice.demo.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Main {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.id("username")).sendKeys("student");
        Thread.sleep(3000);

        driver.findElement(By.id("password")).sendKeys("Password123");
        Thread.sleep(3000);

        WebElement button =  driver.findElement(By.id("submit"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(3000);

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});",button);
        button.click();
        Thread.sleep(3000);




    }
}
