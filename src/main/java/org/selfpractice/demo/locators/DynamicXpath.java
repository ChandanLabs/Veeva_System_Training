package org.selfpractice.demo.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class DynamicXpath {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

//        driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
        driver.get("https://the-internet.herokuapp.com/");

        /*
        --Always remember one things while handling the xpath specially the dynamic xpath we have two methods one is
        > contains(@tagnage, 'value')
        > starts-with(@tagename, 'value')
        > ends-with(@tagname, 'value')

        --How will you handle the dynamic id
        > The best answer is : i can handle it in two different ways first is > using contains and second is starts-with keywords
        */
        driver.findElement(By.xpath("//input[contains(@id, 'test_')]")).sendKeys("Chandan");
        driver.findElement(By.xpath("//input[starts-with(@id, 'test_')]")).sendKeys("Chandan");

    }
}
