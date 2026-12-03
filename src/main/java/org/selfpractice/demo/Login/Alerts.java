package org.selfpractice.demo.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://crm-pro.in/contact");
//        Thread.sleep(3000);
//        driver.findElement(By.linkText("Talk to an Expert")).click();

        driver.findElement(By.name("firstName")).sendKeys("Chandan Kumar");
        driver.findElement(By.name("lastName")).sendKeys("Sah Tell");
        driver.findElement(By.name("email")).sendKeys("chandansah.ai.dev@gmail.com");
        driver.findElement(By.name("phone")).sendKeys("+9779810660944");
        driver.findElement(By.name("message")).sendKeys(
                "Hello, This is Chandan Kumar Sah. Happy to being in tough with you"
        );
        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript();
        driver.findElement(By.name("agreed")).click();
        Thread.sleep(3000);



        driver.quit();
    }
}
