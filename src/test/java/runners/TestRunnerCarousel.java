package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/carousel.feature",
        glue = {"steps"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/carousel-report.html",
                "json:target/cucumber-reports/carousel-report.json",
                "junit:target/cucumber-reports/carousel-report.xml"
        },
        monochrome = true,
        tags = "@Carousel"
)
public class TestRunnerCarousel {
}