package example;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class PhoneCallAutomation {

    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("CPH2467");
        options.setUdid("a5621e7a");

        // Open the phone/dialer app
        options.setAppPackage("com.google.android.dialer");
        options.setAppActivity("com.google.android.dialer.extensions.GoogleDialtactsActivity");
        options.setNoReset(true);

        AndroidDriver driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"), options);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("Dialer opened");

        // ✅ Step 1: Make sure dialpad is open
        // Some dialers open to recents — tap the dialpad tab first
        try {
            WebElement dialpadTab = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                    "new UiSelector().descriptionContains(\"Dialpad\")"
                )
            ));
            dialpadTab.click();
            System.out.println("Dialpad tab opened");
        } catch (Exception e) {
            System.out.println("Already on dialpad or tab not found, continuing...");
        }

        Thread.sleep(1000);

        // ✅ Step 2: Dial the number using content-desc
        String phoneNumber = "9876543210"; // <-- change this
        dialNumber(driver, wait, phoneNumber);

        // ✅ Step 3: Press Call
        pressCall(driver, wait);

        System.out.println("Call initiated!");

        // Wait for call to connect
        Thread.sleep(10000);

        // ✅ Step 4: End the call
        endCall(driver, wait);

        System.out.println("Call ended.");
        driver.quit();
    }

    static void dialNumber(AndroidDriver driver, WebDriverWait wait, String number)
            throws InterruptedException {

        for (char digit : number.toCharArray()) {
            String desc = String.valueOf(digit);

            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                    // content-desc for digits is usually just "1", "2", etc.
                    "new UiSelector().description(\"" + desc + "\")"
                )
            ));
            btn.click();
            Thread.sleep(300); // small delay between taps
            System.out.println("Tapped: " + digit);
        }
    }

    static void pressCall(AndroidDriver driver, WebDriverWait wait) {
        WebElement callBtn = wait.until(ExpectedConditions.elementToBeClickable(
            AppiumBy.androidUIAutomator(
                // "Call" button content-desc — try both variants
                "new UiSelector().descriptionContains(\"Call\")" +
                ".className(\"android.widget.ImageButton\")"
            )
        ));
        callBtn.click();
    }

    static void endCall(AndroidDriver driver, WebDriverWait wait) {
        try {
            WebElement endBtn = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                    "new UiSelector().descriptionContains(\"End\")"
                )
            ));
            endBtn.click();
        } catch (Exception e) {
            System.out.println("End call button not found: " + e.getMessage());
        }
    }
}