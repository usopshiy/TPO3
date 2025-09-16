package configuration;

import com.codeborne.selenide.Configuration;

public class DriverConfig {
    public static void init() {
        Configuration.browserBinary = "/snap/firefox/current/usr/lib/firefox/firefox";
        Configuration.browser = System.getProperty("browser", "firefox");
        Configuration.headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        Configuration.timeout = Long.parseLong(System.getProperty("timeout", "8000"));
        Configuration.pageLoadStrategy = "normal";
        Configuration.savePageSource = true;
        Configuration.headless = true;
    }
}
