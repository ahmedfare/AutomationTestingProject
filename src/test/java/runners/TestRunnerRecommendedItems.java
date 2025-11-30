package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/recommended-items.feature",
        glue = {"steps"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/recommended-items-report.html",
                "json:target/cucumber-reports/recommended-items-report.json",
                "junit:target/cucumber-reports/recommended-items-report.xml"
        },
        monochrome = true,
        tags = "@Recommended"
)
public class TestRunnerRecommendedItems {
}