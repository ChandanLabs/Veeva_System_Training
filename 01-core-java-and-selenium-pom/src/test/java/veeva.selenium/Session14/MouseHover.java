package com.veeva.selenium.Session14;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
    static void main() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/hovers");
        driver.manage().window().maximize();

//        Alert alert = Alert();
        WebElement image = driver.findElement(By.xpath("//div[@class='container']//div[1]//img[1]"));
        Actions action = new Actions(driver);
        action.moveToElement(image).perform();
        action.click().perform();

        System.out.println("user image is: " + image.getText());


    }
}
