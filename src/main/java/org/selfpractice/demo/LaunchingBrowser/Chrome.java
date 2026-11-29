package org.selfpractice.demo.LaunchingBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testpages.eviltester.com/pages/input-elements/form-controls/form-control-elements-instructions/");

        driver.quit();
    }
}
