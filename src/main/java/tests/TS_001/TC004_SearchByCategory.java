package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC004_SearchByCategory extends Base {
    public static void main(String[] args) {
        TC004_SearchByCategory test = new TC004_SearchByCategory();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.linkText("Music")).click(); // category link
            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.toLowerCase().contains("music")) {
                System.out.println("✅ TC004 Passed - Music category results shown.");
            } else {
                System.out.println("❌ TC004 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC004");
            }
        } catch (Exception e) {
            System.out.println("❌ TC004 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC004_Exception");
        } finally {
            teardown();
        }
    }
}

