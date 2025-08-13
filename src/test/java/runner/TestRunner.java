package runner;


import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

//@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/Features",
    glue = {"stepdfs", "Hooks"},
    plugin = {"pretty", "html:target/cucumber-report.html", "json:target/testng-cucumber-report.xml"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests{

}
