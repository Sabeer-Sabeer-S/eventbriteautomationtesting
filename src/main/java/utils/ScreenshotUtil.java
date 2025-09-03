package main.java.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            System.out.println("❌ WebDriver is null. Cannot take screenshot.");
            return;
        }

        try {
            // Take screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Folder for saving screenshots
            String folderPath = "screenshots";
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs(); // create folder if missing
            }

            // File name with timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File dest = new File(folder, testName + "_" + timestamp + ".png");

            // Save screenshot (pure Java, no commons-io needed)
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("📸 Screenshot saved at: " + dest.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("⚠️ Failed to save screenshot for test: " + testName);
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while taking screenshot.");
            e.printStackTrace();
        }
    }
}
