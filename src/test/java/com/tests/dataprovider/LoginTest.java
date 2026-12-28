package com.tests.dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(dataProvider = "db")
    public void perfromLogin() {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.findElement(By.id("input-email")).sendKeys("username");
        driver.findElement(By.id("input-password")).sendKeys("pwd");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        boolean status = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();

        //Maintain a logic to logout once after login
        if (status) {

        }
    }

    @DataProvider(name = "db")
    Object [][] loginData() {
        Object data[][] = {
                {"email@gmail.com", "123#"},
                {"defaultfacebookuser332@gmail.com", "Tests@123"},
                {"secondemail@gmail.com", "email@123"}
        };
        return data;
    }

}
