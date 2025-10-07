package org.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources",
        glue = {"org/stepDefinitions", "org.report"},
        plugin = {"pretty", "html:target/cucumber-reports"},
        tags = "@login"
)
public class TestRunner {
}
