package org.selfpractice.TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SeleniumTest {

    @BeforeTest
    void SetUp() {
        WebDriver driver = new ChromeDriver();
        driver.get("");
        driver.manage().window().fullscreen();



        driver.quit();
    }
//    @Testcases

}
