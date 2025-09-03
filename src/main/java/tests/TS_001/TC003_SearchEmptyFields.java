package main.java.tests.TS_001;



import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC003_SearchEmptyFields extends Base {
    public static void main(String[] args) {
        TC003_SearchEmptyFields test = new TC003_SearchEmptyFields();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            String bodyText = driver.findElement(By.tagName("body")).getText();
            if (bodyText.contains("Enter a keyword") || bodyText.contains("Search term")) {
                System.out.println("✅ TC003 Passed - Error message shown for empty search.");
            } else {
                System.out.println("❌ TC003 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC003");
            }
        } catch (Exception e) {
            System.out.println("❌ TC003 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC003_Exception");
        } finally {
            teardown();
        }
    }
}
