package main.java.tests.TS_001;



import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC005_SearchOnlineEvents extends Base {
    public static void main(String[] args) {
        TC005_SearchOnlineEvents test = new TC005_SearchOnlineEvents();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.linkText("Online Events")).click();
            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.toLowerCase().contains("online")) {
                System.out.println("✅ TC005 Passed - Online events shown.");
            } else {
                System.out.println("❌ TC005 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC005");
            }
        } catch (Exception e) {
            System.out.println("❌ TC005 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC005_Exception");
        } finally {
            teardown();
        }
    }
}
