package example;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class InstaLike {

    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("CPH2467");
        options.setUdid("a5621e7a");

        options.setAppPackage("com.instagram.lite");
        options.setAppActivity(".SplashActivity");
        options.setNoReset(true);

        AndroidDriver driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options);

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Instagram opened");

        Thread.sleep(10000);

        try {

            WebElement likeButton =
                    driver.findElement(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Like\")"));

            likeButton.click();

            System.out.println("Post liked successfully");

        } catch (Exception e) {

            System.out.println("Like button not found");
            System.out.println("Check Appium Inspector for correct locator");

            String source = driver.getPageSource();

            System.out.println(source);
        }

        Thread.sleep(5000);

        driver.quit();
    }
}