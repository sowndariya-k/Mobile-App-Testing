package example;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppShare {

	public static void main(String[] args) throws Exception {

		UiAutomator2Options options = new UiAutomator2Options();

		options.setPlatformName("Android");
		options.setAutomationName("UiAutomator2");
		options.setDeviceName("CPH2467");
		options.setUdid("a5621e7a");

		options.setAppPackage("com.kkdev.crackie");
		options.setAppActivity(".MainActivity");
		options.setNoReset(true);

		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Read fortune text

		WebElement fortune = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='Fortune']"));

		System.out.println("Fortune Found");

		// Click Share Button

		driver.findElement(AppiumBy.xpath(
				"/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/r1.z0/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ScrollView/android.view.View[3]/android.widget.Button"))
				.click();

		// Click WhatsApp

		driver.findElement(AppiumBy.xpath(
				"/hierarchy/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.ScrollView/android.widget.ScrollView/android.widget.LinearLayout/android.widget.TabHost/android.widget.LinearLayout/android.widget.FrameLayout/androidx.viewpager.widget.ViewPager/android.widget.LinearLayout/android.widget.GridView/android.widget.LinearLayout[2]/com.android.intentresolver.widget.OplusResolverDialogViewPager/com.android.internal.widget.RecyclerView/android.widget.LinearLayout[2]/android.widget.ImageView"))
				.click();

		// Select Contact

		driver.findElement(AppiumBy.xpath("//android.widget.RadioButton[@content-desc='SK👻✨']")).click();

		System.out.println("WhatsApp Contact Selected");

		Thread.sleep(5000);

		driver.quit();
	}
}
