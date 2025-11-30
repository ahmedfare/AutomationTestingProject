package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for Automation Exercise
    private By carouselContainer = By.id("slider");
    private By carouselItems = By.cssSelector("#slider-carousel .item");
    private By carouselIndicators = By.cssSelector(".carousel-indicators li");
    private By rightArrow = By.cssSelector(".right control-carousel");
    private By leftArrow = By.cssSelector(".left control-carousel");
    private By activeSlide = By.cssSelector(".item.active");

    public HomePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToHomepage() {
        driver.get("https://automationexercise.com/");
        waitForPageToLoad();
    }

    public boolean isCarouselVisible() {
        try {
            WebElement carousel = driver.findElement(carouselContainer);
            return carousel.isDisplayed();
        } catch (Exception e) {
            System.out.println("Carousel not visible: " + e.getMessage());
            return false;
        }
    }

    public int getNumberOfSlides() {
        List<WebElement> slides = driver.findElements(carouselItems);
        return slides.size();
    }

    public int getNumberOfIndicators() {
        List<WebElement> indicators = driver.findElements(carouselIndicators);
        return indicators.size();
    }

    public boolean hasFunctionalCarousel() {
        return getNumberOfSlides() > 1;
    }

    public void clickRightArrow() {
        try {
            List<WebElement> arrows = driver.findElements(rightArrow);
            if (!arrows.isEmpty()) {
                arrows.get(0).click();
                waitForSlideTransition();
            }
        } catch (Exception e) {
            System.out.println("Right arrow not available: " + e.getMessage());
        }
    }

    public void clickLeftArrow() {
        try {
            List<WebElement> arrows = driver.findElements(leftArrow);
            if (!arrows.isEmpty()) {
                arrows.get(0).click();
                waitForSlideTransition();
            }
        } catch (Exception e) {
            System.out.println("Left arrow not available: " + e.getMessage());
        }
    }

    public void clickDotIndicator(int index) {
        try {
            List<WebElement> indicators = driver.findElements(carouselIndicators);
            if (index >= 0 && index < indicators.size()) {
                indicators.get(index).click();
                waitForSlideTransition();
            }
        } catch (Exception e) {
            System.out.println("Dot indicator not available: " + e.getMessage());
        }
    }

    public int getActiveSlideIndex() {
        List<WebElement> indicators = driver.findElements(carouselIndicators);
        for (int i = 0; i < indicators.size(); i++) {
            if (indicators.get(i).getAttribute("class").contains("active")) {
                return i;
            }
        }
        return -1;
    }

    public String getActiveSlideContent() {
        try {
            List<WebElement> activeSlides = driver.findElements(activeSlide);
            if (!activeSlides.isEmpty()) {
                return activeSlides.get(0).getText();
            }
            return "No active slide found";
        } catch (Exception e) {
            return "Error getting slide content: " + e.getMessage();
        }
    }

    public String getCarouselStructureInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Slides: ").append(getNumberOfSlides()).append("\n");
        info.append("Indicators: ").append(getNumberOfIndicators()).append("\n");
        info.append("Active Index: ").append(getActiveSlideIndex()).append("\n");
        info.append("Has Functional Carousel: ").append(hasFunctionalCarousel());
        return info.toString();
    }

    private void waitForSlideTransition() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void waitForPageToLoad() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}