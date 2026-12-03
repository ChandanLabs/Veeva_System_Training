package org.selfpractice.demo.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ui.freecrm.com/register?lang=en");

        driver.findElement(By.id("email")).sendKeys("chadnansah.ai.dev@gmail.com");
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        Thread.sleep(3000);

        driver.quit();

    }
}
