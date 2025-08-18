package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/resources/Carwale.feature",   // Path to your .feature files
    glue = {"stepdefinition"},                 // Package with your step definition classes
    monochrome = true,                          // Clean console output
    dryRun = false                              // true = just checks for missing steps
)
public class runner extends AbstractTestNGCucumberTests {

	

}
