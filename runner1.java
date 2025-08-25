package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= "C:/Users/neha/eclipse-workspace/nykaa/src/test/resources/Salesforce.feature",
		glue="steps",
		monochrome=true)
public class runner1 extends AbstractTestNGCucumberTests{

}
