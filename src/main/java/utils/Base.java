package main.java.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Base {
    protected WebDriver driver;

    public void setup() {
        try {
            // 🔹 Set path to your ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Sabeer\\eclipse-workspace\\EvenBrite\\Driver\\chromedriver.exe");

            // Chrome options (optional but recommended)
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");

            // Start Chrome
            driver = new ChromeDriver(options);

            // Open website
            driver.get("https://www.eventbrite.com/");
            System.out.println("✅ Browser launched successfully.");
        } catch (Exception e) {
            System.out.println("❌ Error while launching ChromeDriver:");
            e.printStackTrace();
        }
    }

    public void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed successfully.");
        }
    }

    // Quick test (run without TestNG/JUnit)
    public static void main(String[] args) {
        Base base = new Base();
        base.setup();

        try {
            Thread.sleep(5000); // wait 5 sec to see browser
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        base.teardown();
    }
}
