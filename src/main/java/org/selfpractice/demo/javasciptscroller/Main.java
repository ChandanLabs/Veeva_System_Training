package org.selfpractice.demo.javasciptscroller;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    static void main() throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/");
        driver.manage().window().fullscreen();

        // scroller effect
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scollHeight);");

        Thread.sleep(3000);



        driver.close();

    }
}
