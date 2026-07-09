package step_defination;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features ="E:\\Code practice\\rahul_1\\src\\test\\resources\\Fast\\types_of_testing.feature",
		glue = {"step_defination"},
		tags = "@Retesting or @Smoketesting or @Regression",
		plugin = {
			    "pretty",
			    "html:target/cucumber-reports/cucumber.html",
			    "json:target/cucumber-reports/cucumber.json"
			}

		
		
  )

public class TestRunner {

}
