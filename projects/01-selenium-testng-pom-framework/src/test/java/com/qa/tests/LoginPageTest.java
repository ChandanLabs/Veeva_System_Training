package com.qa.tests;
import com.qa.*;
import com.qa.pages.LoginPage;
import com.qa.dataproviders.LoginDataProviders;
import com.qa.utils.ConfigReader;
import com.qa.utils.CsvUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginPageTest extends BaseTest{

    @Test(priority = 1)
    public void loginBtnTest() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.enabled(loginPage.btn));
    }

//    private static final Logger log = LoggerFactory.getLogger(LoginPageTest.class);

    @Test(dependsOnMethods = "loginBtnTest",
            dataProvider = "loginData",
            dataProviderClass = LoginDataProviders.class)
    public void validateLoginPage(String Uname, String pwd, String message) {
        LoginPage loginpage = new LoginPage(driver);


//        loginpage.enterUserName("chandan");
//        loginpage.enterPassword("chandan@123");

        loginpage.login(Uname, pwd);

        String currentURL = driver.getCurrentUrl();
//        Assert.assertEquals(currentURL, "https://www.saucedemo.com/inventory.html");
        if (message.equals("SUCCESS")) {
            Assert.assertTrue(currentURL.contains("inventory.html"));
        }
        else {
            String actual_error = loginpage.getError();
            Assert.assertEquals(actual_error, message);
        }

    }


//    @DataProvider(name = "loginData")
//    public Object[][] loginDetails() {
//        return new Object[][] {
//                {"standard_user","secret_sauce"},
//                {"Invalid_use" , "secret_sauce"},
//                {"standard_user","Invalid_pass"},
//                {"Invalid_use" , "Invalid_pass"}
//        };
//    }

}
