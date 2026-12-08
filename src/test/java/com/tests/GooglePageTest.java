package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class GooglePageTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.google.com");

    }
    @Test(priority = 1)
    public void checkTitle() {
        String tile = driver.getTitle();
        System.out.println(tile);

        // > Always remember that the role of the assertion is to valide the actual and expected result is true or not
        Assert.assertEquals(tile, "Google123", "Title mismatch");

    }
    @Test(priority = -1)
    public void openGoogle() {
        System.out.println("Ggoogle lunch successfully");
    }
    @Test
    public void loginPage() {
        System.out.println("Login required username and password");
    }

    @Test(dependsOnMethods = "loginPage")
    public void HomePage() {
        System.out.println("This is Home Page");
    }

    @AfterMethod
    public void tearDown()  {
        driver.quit();
    }
}
