package com.ui.framework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/alerts-dialogs.feature",
        //tags = "@TC09 or  @TC10",
        // tags = "not @TC05"
        // tags = "@TC05 and @TC06"
        glue = {"com.ui.framework.steps", "com.ui.framework.hooks"},
         dryRun = false,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-report.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Generates Allure results
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}