package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/scrolling.feature",
        glue = {"steps"},
        plugin = {"pretty", "html:target/cucumber-reports/scroll-report.html"},
        monochrome = true,
        tags = "@Scroll"
)
public class TestRunnerScroll {
}