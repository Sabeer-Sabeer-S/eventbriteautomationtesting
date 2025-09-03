package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC006_SearchCaseSensitivity extends Base {
    public static void main(String[] args) {
        TC006_SearchCaseSensitivity test = new TC006_SearchCaseSensitivity();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("CONCERT");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            String results = driver.findElement(By.tagName("body")).getText();
            if (results.toLowerCase().contains("concert")) {
                System.out.println("✅ TC006 Passed - Case insensitive search works.");
            } else {
                System.out.println("❌ TC006 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC006");
            }
        } catch (Exception e) {
            System.out.println("❌ TC006 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC006_Exception");
        } finally {
            teardown();
        }
    }
}
