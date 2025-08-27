import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Run {

    @Test
    public void OpenChromeAndVisitSite() throws MalformedURLException, InterruptedException {
        // إعدادات Appium لفتح Google Chrome
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Amir")
                .setPlatformName("Android")
                .setAppPackage("com.android.chrome")
                .setAppActivity("com.google.android.apps.chrome.Main")
                .setNoReset(true); // علشان يحتفظ بالجلسة وما يفتح كل مرة من الأول

        URL appiumServerURL = new URL("http://127.0.0.1:4723/wd/hub");
        AndroidDriver driver = new AndroidDriver(appiumServerURL, options);

        // فتح الموقع الأول
        driver.get("https://ashtar-web-staging.web.app/#/home");
        Thread.sleep(5000); // استنى لحد ما الصفحة تفتح

        // التنقل بين باقي الصفحات في نفس التاب
        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/zaker';");
        Thread.sleep(10000);

        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/teachers';");
        Thread.sleep(10000);

        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/about-ashtar';");
        Thread.sleep(10000);

        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/contact-us';");
        Thread.sleep(3000);

        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/register-phone-number';");
        Thread.sleep(3000);

        driver.executeScript("window.location.href='https://ashtar-web-staging.web.app/#/login';");
        Thread.sleep(3000);

        // متقفلش البراوزر لو انت عاوز يفضل شغال
        // driver.quit();
    }
}
