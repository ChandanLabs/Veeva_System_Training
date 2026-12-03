package com.veeva.selenium.Session14;

import org.openqa.selenium.chrome.ChromeDriver;

public class KeysMethod {
    static void main() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/key_presses");

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();



        driver.quit();
    }
}
