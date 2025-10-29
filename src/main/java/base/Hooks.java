package base;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.SeleniumUtils;
import utils.ExtentReportManager;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        // start browser and create Extent test
        SeleniumUtils.launchBrowser();
        if (ExtentReportManager.getTest() == null) {
            ExtentReportManager.createTest(scenario.getName());
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            ExtentReportManager.getTest().fail("Scenario Failed: " + scenario.getName());
        } else {
            ExtentReportManager.getTest().pass("Scenario Passed: " + scenario.getName());
        }

        SeleniumUtils.closeBrowser();
        ExtentReportManager.flushReport();
    }
}
