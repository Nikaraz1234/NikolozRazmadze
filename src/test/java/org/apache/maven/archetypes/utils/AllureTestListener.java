package org.apache.maven.archetypes.utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverHolder.get();
        AllureAttachments.url(driver);
        AllureAttachments.screenshot(driver);
        AllureAttachments.pageSource(driver);
    }
}
