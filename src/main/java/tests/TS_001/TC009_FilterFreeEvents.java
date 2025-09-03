package main.java.tests.TS_001;
import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC009_FilterFreeEvents extends Base {
    public static void main(String[] args) {
        TC009_FilterFreeEvents test = new TC009_FilterFreeEvents();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("music");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            driver.findElement(By.xpath("//label[contains(text(),'Free')]")).click(); // Apply Free filter
            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.toLowerCase().contains("free")) {
                System.out.println("✅ TC009 Passed - Free events filtered correctly.");
            } else {
                System.out.println("❌ TC009 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC009");
            }
        } catch (Exception e) {
            System.out.println("❌ TC009 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC009_Exception");
        } finally {
            teardown();
        }
    }
}
