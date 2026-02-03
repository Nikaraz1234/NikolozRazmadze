package org.apache.maven.archetypes.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {

    private static final String URL = "https://demo.automationtesting.in/Alerts.html";

    private final By textboxTab = By.cssSelector("a[href='#Textbox']");
    private final By promptButton = By.cssSelector("button[onclick='promptbox()']");
    private final By resultText = By.id("demo1");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open alerts page")
    public AlertsPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Open 'Textbox' tab")
    public AlertsPage goToTextboxTab() {
        safeClick(textboxTab);
        return this;
    }

    @Step("Click prompt button")
    public AlertsPage openPrompt() {
        safeClick(promptButton);
        return this;
    }

    @Step("Type '{text}' in prompt and accept")
    public AlertsPage typeInPromptAndAccept(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    @Step("Get result text")
    public String getResultText() {
        return visible(resultText).getText();
    }
}
