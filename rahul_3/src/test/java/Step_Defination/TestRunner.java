package Step_Defination;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="E:\\Code practice\\rahul_3\\src\\test\\resources\\Features\\Exp_testing.feature",
		glue = {"Step_Defination"},
		tags = "@Smoketesting or @Retesting or @Regressiontesting",
		plugin = {
				"pretty",
				"json:target/cucumber-reports/cucumber.json"
		}
		)
public class TestRunner {

}
