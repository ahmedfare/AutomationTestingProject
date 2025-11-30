package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/subscription_home.feature",
        glue = {"steps", "pages", "utils"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/subscription-home-report.html",
                "json:target/cucumber-reports/subscription-home-report.json",
                "junit:target/cucumber-reports/subscription-home-report.xml"
        },
        monochrome = true,
        tags = "@Subscription"
)
public class TestRunnerSubscription {
}