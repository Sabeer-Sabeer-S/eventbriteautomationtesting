package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC001_SearchValidKeyword extends Base {
    public static void main(String[] args) {
        TC001_SearchValidKeyword test = new TC001_SearchValidKeyword();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("music");
            driver.findElement(By.id("locationPicker")).sendKeys("New York");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            String results = driver.findElement(By.tagName("body")).getText();
            if (results.toLowerCase().contains("music")) {
                System.out.println("✅ TC001 Passed - Music events in New York shown.");
            } else {
                System.out.println("❌ TC001 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC001");
            }
        } catch (Exception e) {
            System.out.println("❌ TC001 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC001_Exception");
        } finally {
            teardown();
        }
    }
}
