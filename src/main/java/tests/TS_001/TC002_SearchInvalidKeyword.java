package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC002_SearchInvalidKeyword extends Base {
    public static void main(String[] args) {
        TC002_SearchInvalidKeyword test = new TC002_SearchInvalidKeyword();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("xyz123");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.contains("No results") || bodyText.contains("no events")) {
                System.out.println("✅ TC002 Passed - No results for xyz123.");
            } else {
                System.out.println("❌ TC002 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC002");
            }
        } catch (Exception e) {
            System.out.println("❌ TC002 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC002_Exception");
        } finally {
            teardown();
        }
    }
}

