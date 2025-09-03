package TC033_LoginValidCredentials.copy;



import org.openqa.selenium.By;

import main.java.utils.Base;
import main.java.utils.ScreenshotUtil;

public class TC033_LoginValidCredentials extends Base {
    public static void main(String[] args) {
        TC033_LoginValidCredentials test = new TC033_LoginValidCredentials();
        test.runTest();
    }

    public void runTest() {
        try {
            setup();
            driver.findElement(By.linkText("Log In")).click();
            driver.findElement(By.id("email")).sendKeys("test@example.com");
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("submit")).click();

            String body = driver.findElement(By.tagName("body")).getText();
            if (body.contains("Welcome") || body.contains("Home")) {
                System.out.println("✅ TC033 Passed - Login successful.");
            } else {
                System.out.println("❌ TC033 Failed");
                ScreenshotUtil.captureScreenshot(driver, "TC033");
            }
        } catch (Exception e) {
            System.out.println("❌ TC033 Failed with Exception: " + e.getMessage());
            ScreenshotUtil.captureScreenshot(driver, "TC033_Exception");
        } finally {
            teardown();
        }
    }
}
