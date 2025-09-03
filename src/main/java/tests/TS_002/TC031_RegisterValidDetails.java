package main.java.tests.TS_002;


import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC031_RegisterValidDetails extends Base {
    public static void main(String[] args) {
        TC031_RegisterValidDetails test = new TC031_RegisterValidDetails();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.linkText("Sign Up")).click();
            driver.findElement(By.id("email")).sendKeys("test@example.com");
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("name")).sendKeys("Test User");
            driver.findElement(By.id("submit")).click();

            String pageText = driver.findElement(By.tagName("body")).getText();
            if (pageText.contains("Welcome") || pageText.contains("Home")) {
                System.out.println("✅ TC031 Passed - Account created successfully.");
            } else {
                System.out.println("❌ TC031 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC031");
            }
        } catch (Exception e) {
            System.out.println("❌ TC031 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC031_Exception");
        } finally {
            teardown();
        }
    }
}
