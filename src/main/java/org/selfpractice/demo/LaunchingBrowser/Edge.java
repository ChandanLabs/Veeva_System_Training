package org.selfpractice.demo.LaunchingBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Edge {
    static void main() {
        WebDriver driver = new EdgeDriver();
        WebDriver driver1 = new FirefoxDriver();
//        WebDriver driver2 = new ChromiumDriver();

        driver.get("https://testpages.eviltester.com/pages/input-elements/form-controls/form-control-elements-instructions/");
        driver.manage().window().fullscreen();
    }
}
