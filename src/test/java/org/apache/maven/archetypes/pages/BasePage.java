package org.apache.maven.archetypes.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    @Step("Click: {locator}")
    protected void safeClick(By locator) {
        try {
            clickable(locator).click();
        } catch (ElementClickInterceptedException | TimeoutException e) {
            jsClick(locator);
        }
    }

    @Step("Type '{text}' into: {locator}")
    protected void type(By locator, String text) {
        WebElement el = visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    @Step("Scroll into view: {locator}")
    protected void scrollIntoView(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", el
        );
    }

    @Step("JavaScript click: {locator}")
    protected void jsClick(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    @Step("Remove fixed banners/footers if they block clicks")
    protected void removeObstructions() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "let footer=document.querySelector('footer'); if(footer) footer.remove();" +
                            "let banner=document.getElementById('fixedban'); if(banner) banner.remove();"
            );
        } catch (Exception ignored) {
        }
    }
}
