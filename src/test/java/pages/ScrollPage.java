package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class ScrollPage {
    private WebDriver driver;
    private JavascriptExecutor js;

    public ScrollPage() {
        this.driver = DriverFactory.getDriver();
        this.js = (JavascriptExecutor) driver;
    }

    public void navigateToHomepage() {
        driver.get("https://automationexercise.com/");
        try { Thread.sleep(2000); } catch (Exception e) {}
    }

    public boolean hasScrollableContent() {
        try {
            long pageHeight = (Long) js.executeScript("return document.body.scrollHeight");
            long viewportHeight = (Long) js.executeScript("return window.innerHeight");
            return pageHeight > viewportHeight;
        } catch (Exception e) {
            return false;
        }
    }

    public long getScrollPosition() {
        try {
            return (Long) js.executeScript("return window.pageYOffset;");
        } catch (Exception e) {
            return 0;
        }
    }

    public void scrollDown(int pixels) {
        js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
        try { Thread.sleep(500); } catch (Exception e) {}
    }

    public void scrollUp(int pixels) {
        js.executeScript("window.scrollBy(0, arguments[0]);", -pixels);
        try { Thread.sleep(500); } catch (Exception e) {}
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        try { Thread.sleep(1000); } catch (Exception e) {}
    }

    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
        try { Thread.sleep(1000); } catch (Exception e) {}
    }
}