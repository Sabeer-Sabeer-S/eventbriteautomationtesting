package main.java.tests.TS_002;



import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC032_RegisterDuplicateEmail extends Base {
    public static void main(String[] args) {
        TC032_RegisterDuplicateEmail test = new TC032_RegisterDuplicateEmail();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.linkText("Sign Up")).click();
            driver.findElement(By.id("email")).sendKeys("existing@example.com");
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("name")).sendKeys("Existing User");
            driver.findElement(By.id("submit")).click();

            String msg = driver.findElement(By.tagName("body")).getText();
            if (msg.contains("Email already in use") || msg.contains("Email taken")) {
                System.out.println("✅ TC032 Passed - Duplicate email handled.");
            } else {
                System.out.println("❌ TC032 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC032");
            }
        } catch (Exception e) {
            System.out.println("❌ TC032 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC032_Exception");
        } finally {
            teardown();
        }
    }
}
