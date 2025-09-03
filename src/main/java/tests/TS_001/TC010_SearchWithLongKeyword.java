package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC010_SearchWithLongKeyword extends Base {
    public static void main(String[] args) {
        TC010_SearchWithLongKeyword test = new TC010_SearchWithLongKeyword();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            String longKeyword = "a".repeat(120);
            driver.findElement(By.id("event-search-keyword")).sendKeys(longKeyword);
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.toLowerCase().contains("too long") || bodyText.toLowerCase().contains("invalid")) {
                System.out.println("✅ TC010 Passed - Long keyword handled.");
            } else {
                System.out.println("❌ TC010 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC010");
            }
        } catch (Exception e) {
            System.out.println("❌ TC010 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC010_Exception");
        } finally {
            teardown();
        }
    }
}
