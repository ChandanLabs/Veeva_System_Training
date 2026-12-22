package org.qa.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"org.qa.stepdefinitions", "org.qa.hooks"},
        plugin = {"pretty"},
        monochrome = true
)
public class TestRunner{

}
