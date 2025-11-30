package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

public class RecommendedItemsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for Recommended Items section
    private By recommendedSection = By.xpath("//h2[contains(text(), 'recommended items')]");
    private By recommendedItemsContainer = By.cssSelector(".recommended_items");
    private By recommendedItems = By.cssSelector(".recommended_items .item");
    private By recommendedRightArrow = By.cssSelector(".recommended-item-control.right");
    private By recommendedLeftArrow = By.cssSelector(".recommended-item-control.left");
    private By activeRecommendedItem = By.cssSelector(".recommended_items .item.active");
    private By productNames = By.cssSelector(".recommended_items .productinfo p");

    public RecommendedItemsPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void navigateToHomepage() {
        driver.get("https://automationexercise.com/");
        waitForPageToLoad();
    }

    public boolean isRecommendedSectionVisible() {
        try {
            // Scroll to recommended items section
            scrollToRecommendedSection();

            WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(recommendedSection));
            return section.isDisplayed();
        } catch (Exception e) {
            System.out.println("Recommended items section not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean isRecommendedItemsContainerVisible() {
        try {
            WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(recommendedItemsContainer));
            return container.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickRecommendedRightArrow() {
        try {
            System.out.println("Looking for recommended items right arrow...");
            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(recommendedRightArrow));
            System.out.println("Recommended right arrow found, clicking...");
            arrow.click();
            System.out.println("Recommended right arrow clicked successfully");
            waitForCarouselTransition();
        } catch (Exception e) {
            System.out.println("Recommended right arrow not found, trying alternative selectors...");
            // Try alternative selectors
            tryAlternativeArrowSelectors("next");
        }
    }

    public void clickRecommendedLeftArrow() {
        try {
            System.out.println("Looking for recommended items left arrow...");
            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(recommendedLeftArrow));
            System.out.println("Recommended left arrow found, clicking...");
            arrow.click();
            System.out.println("Recommended left arrow clicked successfully");
            waitForCarouselTransition();
        } catch (Exception e) {
            System.out.println("Recommended left arrow not found, trying alternative selectors...");
            // Try alternative selectors
            tryAlternativeArrowSelectors("prev");
        }
    }

    private void tryAlternativeArrowSelectors(String direction) {
        try {
            By alternativeArrow;
            if (direction.equals("next")) {
                alternativeArrow = By.cssSelector(".recommended_items a[data-slide='next']");
            } else {
                alternativeArrow = By.cssSelector(".recommended_items a[data-slide='prev']");
            }

            WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(alternativeArrow));
            arrow.click();
            System.out.println("Recommended " + direction + " arrow clicked using alternative selector");
            waitForCarouselTransition();
        } catch (Exception ex) {
            throw new RuntimeException("Recommended " + direction + " arrow not clickable: " + ex.getMessage());
        }
    }

    public int getActiveRecommendedItemIndex() {
        List<WebElement> items = driver.findElements(recommendedItems);
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getAttribute("class").contains("active")) {
                return i;
            }
        }
        return -1;
    }

    public int getTotalRecommendedItems() {
        return driver.findElements(recommendedItems).size();
    }

    public List<String> getVisibleProductNames() {
        List<WebElement> productElements = driver.findElements(productNames);
        return productElements.stream()
                .map(WebElement::getText)
                .toList();
    }

    public String getActiveRecommendedItemContent() {
        try {
            WebElement activeItem = wait.until(ExpectedConditions.visibilityOfElementLocated(activeRecommendedItem));
            return activeItem.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isNotOnFirstSet() {
        return getActiveRecommendedItemIndex() > 0;
    }

    public boolean isRecommendedRightArrowEnabled() {
        try {
            WebElement arrow = driver.findElement(recommendedRightArrow);
            return arrow.isEnabled() && arrow.isDisplayed();
        } catch (Exception e) {
            // Try alternative selector
            try {
                WebElement arrow = driver.findElement(By.cssSelector(".recommended_items a[data-slide='next']"));
                return arrow.isEnabled() && arrow.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public boolean isRecommendedLeftArrowEnabled() {
        try {
            WebElement arrow = driver.findElement(recommendedLeftArrow);
            return arrow.isEnabled() && arrow.isDisplayed();
        } catch (Exception e) {
            // Try alternative selector
            try {
                WebElement arrow = driver.findElement(By.cssSelector(".recommended_items a[data-slide='prev']"));
                return arrow.isEnabled() && arrow.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public void scrollToRecommendedSection() {
        try {
            WebElement section = driver.findElement(recommendedSection);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", section);
            wait.until(ExpectedConditions.visibilityOf(section));
            Thread.sleep(1000); // Wait for scroll to complete
        } catch (Exception e) {
            System.out.println("Could not scroll to recommended section: " + e.getMessage());
        }
    }

    public void printRecommendedItemsInfo() {
        System.out.println("=== Recommended Items Information ===");
        System.out.println("Total recommended items: " + getTotalRecommendedItems());
        System.out.println("Active item index: " + getActiveRecommendedItemIndex());
        System.out.println("Visible product names: " + getVisibleProductNames());
        System.out.println("Right arrow enabled: " + isRecommendedRightArrowEnabled());
        System.out.println("Left arrow enabled: " + isRecommendedLeftArrowEnabled());
        System.out.println("=====================================");
    }

    private void waitForCarouselTransition() {
        try {
            Thread.sleep(2000); // Wait for carousel animation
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