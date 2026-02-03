package org.apache.maven.archetypes.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PracticeFormPage extends BasePage {

    private static final String URL = "https://demoqa.com/automation-practice-form";

    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");

    // DemoQA radios are hidden; click the label
    private final By maleLabel = By.cssSelector("label[for='gender-radio-1']");

    private final By mobile = By.id("userNumber");
    private final By submit = By.id("submit");

    private final By modalContent = By.className("modal-content");
    private final By closeLargeModal = By.id("closeLargeModal");

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open DemoQA practice form")
    public PracticeFormPage open() {
        driver.get(URL);
        removeObstructions();
        return this;
    }

    @Step("Set first name: {value}")
    public PracticeFormPage setFirstName(String value) {
        type(firstName, value);
        return this;
    }

    @Step("Set last name: {value}")
    public PracticeFormPage setLastName(String value) {
        type(lastName, value);
        return this;
    }

    @Step("Set email: {value}")
    public PracticeFormPage setEmail(String value) {
        type(email, value);
        return this;
    }

    @Step("Select gender: Male")
    public PracticeFormPage selectMale() {
        safeClick(maleLabel);
        return this;
    }

    @Step("Set mobile number: {value}")
    public PracticeFormPage setMobile(String value) {
        type(mobile, value);
        return this;
    }

    @Step("Submit form")
    public PracticeFormPage submit() {
        removeObstructions();
        scrollIntoView(submit);
        safeClick(submit);
        return this;
    }

    @Step("Wait for modal and get modal text")
    public String waitForModalAndGetText() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
        return modal.getText();
    }

    @Step("Close modal")
    public PracticeFormPage closeModal() {
        safeClick(closeLargeModal);
        return this;
    }
}
