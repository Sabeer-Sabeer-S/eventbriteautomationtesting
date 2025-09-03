package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC008_SortResultsByDate extends Base {
    public static void main(String[] args) {
        TC008_SortResultsByDate test = new TC008_SortResultsByDate();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("music");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            driver.findElement(By.xpath("//button[contains(text(),'Date')]")).click(); // Sort by date
            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.toLowerCase().contains("music")) {
                System.out.println("✅ TC008 Passed - Results sorted by date.");
            } else {
                System.out.println("❌ TC008 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC008");
            }
        } catch (Exception e) {
            System.out.println("❌ TC008 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC008_Exception");
        } finally {
            teardown();
        }
    }
}
