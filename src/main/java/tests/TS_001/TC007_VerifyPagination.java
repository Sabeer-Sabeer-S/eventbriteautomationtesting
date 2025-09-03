package main.java.tests.TS_001;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC007_VerifyPagination extends Base {
    public static void main(String[] args) {
        TC007_VerifyPagination test = new TC007_VerifyPagination();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.id("event-search-keyword")).sendKeys("music");
            driver.findElement(By.id("locationPicker")).sendKeys("New York");
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();

            driver.findElement(By.linkText("2")).click(); // Go to page 2
            String url = driver.getCurrentUrl();
            if (url.contains("page=2")) {
                System.out.println("✅ TC007 Passed - Pagination works.");
            } else {
                System.out.println("❌ TC007 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC007");
            }
        } catch (Exception e) {
            System.out.println("❌ TC007 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC007_Exception");
        } finally {
            teardown();
        }
    }
}
