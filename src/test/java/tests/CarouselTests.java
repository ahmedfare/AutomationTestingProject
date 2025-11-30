package tests;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/carousel.feature",
        glue = {"steps", "utils"},
        plugin = {"pretty", "html:target/cucumber-reports/carousel"},
        tags = "@Carousel"
)
public class CarouselTests {
}