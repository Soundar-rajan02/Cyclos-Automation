package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.BeforeClass;
import utils.ExtentReportManager;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepdefinitions", "base"},
        plugin = {
                "pretty",
                "html:target/cucumber.html",
                "json:target/cucumber.json"
        },
        tags = "@Excelandexcelcompareandpayment"
)
public class TestRunner {
    @BeforeClass
    public static void setup() {
        ExtentReportManager.initReport();
    }
}
