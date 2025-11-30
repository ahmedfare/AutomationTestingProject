package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/CheckOut.feature",
        glue = {"steps"},
        plugin = {
                "pretty",
                "html:target/checkout-report.html",
                "json:target/checkout.json"
        },
        monochrome = true,
        tags = "@Checkout"
)
public class TestRunnerCheckOut extends AbstractTestNGCucumberTests {
}
