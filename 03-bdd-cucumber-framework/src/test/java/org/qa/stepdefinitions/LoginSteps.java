package org.qa.stepdefinitions;

import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.App;
import org.openqa.selenium.By;
import org.qa.hooks.ApplicationHooks;
import org.testng.Assert;

public class LoginSteps {

    @Given("user on the saucedemo page")
    public void user_on_login_page() {
        ApplicationHooks.driver.get("https://www.saucedemo.com/");
    }
    @When("user enters the username {string} and password {string}")
    public void enter_value(String username, String password) {
        ApplicationHooks.driver.findElement(By.xpath("//input[@class='input_error form_input' and @placeholder='Username']")).sendKeys(username);
        ApplicationHooks.driver.findElement(By.xpath("//input[@class='input_error form_input' and @placeholder='Password']")).sendKeys(password);
    }
    @And("user click on login button")
    public void loginBtn() {
        ApplicationHooks.driver.findElement(By.xpath("//input[@class='submit-button btn_action']")).click();

    }
    @Then("use should be redirected to Inventory page")
    public void login() {
        String currentUrl = ApplicationHooks.driver.getCurrentUrl();
        assert currentUrl != null;
        Assert.assertTrue(currentUrl.contains("https://www.saucedemo.com/inventory.html"),"user is ubale to redicted to the inventory page");
    }
}
