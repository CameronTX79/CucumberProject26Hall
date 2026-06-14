package Runners;

import io.cucumber.junit.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/fetures",
glue = "stepdefinitions",
dryRun = false,
monochrome = true,
plugin = {
                "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json"
}
)
public class TestRunners extends AbstractTestNGCucumberTests {
    // This serves as the engine execution hook for TestNG to run your Cucumber scenarios
}
