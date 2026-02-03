package org.apache.maven.archetypes.utils;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class AllureAttachments {

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] screenshot(WebDriver driver) {
        return driver == null ? new byte[0]
                : ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Page Source", type = "text/html")
    public static String pageSource(WebDriver driver) {
        return driver == null ? "" : driver.getPageSource();
    }

    @Attachment(value = "Current URL", type = "text/plain")
    public static String url(WebDriver driver) {
        return driver == null ? "" : driver.getCurrentUrl();
    }
}
