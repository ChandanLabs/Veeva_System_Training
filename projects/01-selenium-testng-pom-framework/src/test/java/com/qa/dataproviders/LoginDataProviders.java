package com.qa.dataproviders;

import com.qa.utils.CsvUtils;
import org.testng.annotations.DataProvider;

public class LoginDataProviders {


    /*
    @DataProvider(name = "loginData")
    public Object[][] logiDetails() {
        String path = System.getProperty("user.dir")+"\\src\\test\\resources\\loginData.csv";
        return CsvUtils.readCSVData(path);
    }
    */

    @DataProvider(name = "loginData")
    public Object[][] logindata() {
        String path = "./src/test/resources/loginData.csv";
        return CsvUtils.readCSVData(path);
    }
}
