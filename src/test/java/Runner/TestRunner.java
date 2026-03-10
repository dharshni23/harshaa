package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "classpath:Feature",
    glue = "Test",
    plugin = {"pretty", "html:target/cucumber-report.html", "summary"},
    monochrome = true
)
public class TestRunner {}