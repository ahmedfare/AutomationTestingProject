package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/subscription_cart.feature",
        glue = {"steps", "utils"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cart-subscription.html",
                "json:target/cucumber-reports/cart-subscription.json"
        },
        tags = "@Subscription and @Cart",
        monochrome = true
)
public class TestRunnerCartSubs {
}