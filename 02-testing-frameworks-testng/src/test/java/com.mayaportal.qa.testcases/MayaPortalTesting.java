package com.mayaportal.qa.testcases;


import com.mayaportal.qa.pages.MayaPortal;
import com.mayaportal.qa.pages.MayaPortalLogin;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class MayaPortalTesting {
    private static final Logger log = LoggerFactory.getLogger(MayaPortalTesting.class);

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://maya.adityauniversity.in/");

        //Go to maya portal and click on login button
        MayaPortal portal = new MayaPortal(driver);
        portal.performLogin();
        System.out.println(driver.getCurrentUrl());

        //set the username and password and fill the required test details
        MayaPortalLogin login = new MayaPortalLogin(driver);
        login.setUserName("2A91A0511");
        System.out.println(driver.getTitle());
        login.setUserPassword("Chandan@321");
        System.out.println(driver.getTitle());
        login.Onclick();


    }
}
