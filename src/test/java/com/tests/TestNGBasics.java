package com.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class TestNGBasics {

    // Pre-Conditions Annotation - Starting with @Before...
    @BeforeSuite
    public void setUp() {
        System.out.println("Set up System property for the Chrome");
    }

    @BeforeClass
    public void launchBrowser() {
        System.out.println("Browser launch successfully");
    }

    @BeforeTest
    public void useName() {
        System.out.println("UserName must be required");
    }

    @BeforeMethod
    public void enterURL() {
        System.out.println("Enter the URl");
    }

    // Test case > starting with @Test
    @Test
    public void checkData() {
        System.out.println("Yes the person Login Successfully");
    }

    // post conditions > starting with @After....
    @AfterMethod
    public void confirmMessage() {
        System.out.println("Login successfully Completed");
    }

    @AfterTest
    public void deleteAllCookies() {
        System.out.println("All the cookies deleted Successfully");
    }

    @AfterClass
    public void closeBrowser() {
        System.out.println("Browser closed !");
    }

    @AfterSuite
    public void testReport() {
        System.out.println("Test report generated");
    }

}

