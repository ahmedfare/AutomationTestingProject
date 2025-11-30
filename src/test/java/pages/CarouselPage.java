package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

public class CarouselPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Correct locators for Automation Exercise website
    private By logo = By.cssSelector("img[alt='Website for automation practice']");
    private By carouselContainer = By.id("slider");
    private By carouselSlides = By.cssSelector("#slider-carousel .item");
    private By rightArrow = By.cssSelector(".right.carousel-control"); // Fixed selector
    private By leftArrow = By.cssSelector(".left.carousel-control");   // Fixed selector
    private By carouselIndicators = By.cssSelector(".carousel-indicators li");
    private By activeSlide = By.cssSelector(".item.active");

    public CarouselPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void navigateToHomepage() {
        driver.get("https://automationexercise.com/");
        waitForPageToLoad();
    }

    public boolean isLogoDisplayed() {
        try {
            WebElement logoElement = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
            return logoElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCarouselPresent() {
        try {
            WebElement carousel = wait.until(ExpectedConditions.visibilityOfElementLocated(carouselContainer));
            return carousel.isDisplayed();
        } catch (Exception e) {
            return false;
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

    public String getActiveSlideText() {
        try {
            WebElement activeSlideElement = wait.until(ExpectedConditions.visibilityOfElementLocated(activeSlide));
            return activeSlideElement.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getActiveSlideHeading() {
        try {
            WebElement activeSlideElement = wait.until(ExpectedConditions.visibilityOfElementLocated(activeSlide));
            WebElement heading = activeSlideElement.findElement(By.cssSelector("h1, h2"));
            return heading.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickRightArrow() {
        try {
            System.out.println("Looking for right arrow...");
            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(rightArrow));
            System.out.println("Right arrow found, clicking...");
            arrow.click();
            System.out.println("Right arrow clicked successfully");
        } catch (Exception e) {
            System.out.println("Right arrow not found, trying alternative selector...");
            // Try alternative selector
            try {
                By altRightArrow = By.cssSelector("a[data-slide='next']");
                WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(altRightArrow));
                arrow.click();
                System.out.println("Right arrow clicked using alternative selector");
            } catch (Exception ex) {
                throw new RuntimeException("Right arrow not clickable: " + ex.getMessage());
            }
        }
    }

    public void clickLeftArrow() {
        try {
            System.out.println("Looking for left arrow...");
            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(leftArrow));
            System.out.println("Left arrow found, clicking...");
            arrow.click();
            System.out.println("Left arrow clicked successfully");
        } catch (Exception e) {
            System.out.println("Left arrow not found, trying alternative selector...");
            // Try alternative selector
            try {
                By altLeftArrow = By.cssSelector("a[data-slide='prev']");
                WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(altLeftArrow));
                arrow.click();
                System.out.println("Left arrow clicked using alternative selector");
            } catch (Exception ex) {
                throw new RuntimeException("Left arrow not clickable: " + ex.getMessage());
            }
        }
    }

    public void clickDotIndicator(int index) {
        try {
            List<WebElement> indicators = driver.findElements(carouselIndicators);
            if (index >= 0 && index < indicators.size()) {
                System.out.println("Clicking dot indicator at index: " + index);
                WebElement dot = wait.until(ExpectedConditions.elementToBeClickable(indicators.get(index)));
                dot.click();
                System.out.println("Dot indicator clicked successfully");
                waitForSlideTransition();
            }
        } catch (Exception e) {
            throw new RuntimeException("Dot indicator not clickable: " + e.getMessage());
        }
    }

    public boolean isRightArrowEnabled() {
        try {
            WebElement arrow = driver.findElement(rightArrow);
            return arrow.isEnabled() && arrow.isDisplayed();
        } catch (Exception e) {
            // Try alternative selector
            try {
                WebElement arrow = driver.findElement(By.cssSelector("a[data-slide='next']"));
                return arrow.isEnabled() && arrow.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public boolean isLeftArrowEnabled() {
        try {
            WebElement arrow = driver.findElement(leftArrow);
            return arrow.isEnabled() && arrow.isDisplayed();
        } catch (Exception e) {
            // Try alternative selector
            try {
                WebElement arrow = driver.findElement(By.cssSelector("a[data-slide='prev']"));
                return arrow.isEnabled() && arrow.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public void waitForSlideTransition(int previousIndex) {
        try {
            // Wait until the slide index changes
            wait.until(driver -> {
                int currentIndex = getActiveSlideIndex();
                return currentIndex != previousIndex;
            });
            // Additional wait for animation to complete
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Slide transition wait completed with exception: " + e.getMessage());
        }
    }

    public void waitForSlideTransition() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getTotalSlides() {
        return driver.findElements(carouselSlides).size();
    }

    public int getTotalIndicators() {
        return driver.findElements(carouselIndicators).size();
    }

    public boolean isNotOnFirstItem() {
        return getActiveSlideIndex() > 0;
    }

    public boolean isNotOnLastItem() {
        int totalSlides = getTotalSlides();
        return getActiveSlideIndex() < totalSlides - 1;
    }

    public void printCarouselInfo() {
        System.out.println("=== Carousel Information ===");
        System.out.println("Total slides: " + getTotalSlides());
        System.out.println("Total indicators: " + getTotalIndicators());
        System.out.println("Active slide index: " + getActiveSlideIndex());
        System.out.println("Active slide heading: " + getActiveSlideHeading());

        // Check arrows
        System.out.println("Right arrow enabled: " + isRightArrowEnabled());
        System.out.println("Left arrow enabled: " + isLeftArrowEnabled());
        System.out.println("============================");
    }

    private void waitForPageToLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}