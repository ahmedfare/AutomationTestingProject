package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/contactUs.feature",
        glue = {"steps"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/ContactUsReport.html",
                "json:target/cucumber-reports/ContactUsReport.json"
        },
        monochrome = true
)
public class TestRunnerContactUs extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
    @CucumberOptions(
             features = "src/test/resources/features/subscription.feature",

            glue = {"steps"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-reports/SubscriptionReport.html",
                    "json:target/cucumber-reports/SubscriptionReport.json"
            },

            monochrome = true
    )
    public class TestRunnerSubscription extends AbstractTestNGCucumberTests {

        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
            return super.scenarios();
        }
    }
}
