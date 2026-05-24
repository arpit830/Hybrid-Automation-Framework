package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/featuresFiles",
        glue = {"hooks","stepDefinations"},
        plugin = {  "pretty",
        	    },
        tags ="@Home"
)

public class TestRunner {

}
