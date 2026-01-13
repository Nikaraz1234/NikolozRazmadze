package org.apache.maven.archetypes.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class FormTests extends BaseTest {

    @Test
    public void fillFormAndVerifyPopup() {
        driver.get("https://demoqa.com/automation-practice-form");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("firstName")).sendKeys("Nikoloz");
        driver.findElement(By.id("lastName")).sendKeys("Razmadze");
        driver.findElement(By.id("userEmail")).sendKeys("nika.razmadze68@gmail.com");
        driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click(); // Male
        driver.findElement(By.id("userNumber")).sendKeys("551238239");

        WebElement submitBtn = driver.findElement(By.id("submit"));
        submitBtn.click();

        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
        String modalText = modal.getText();

        Assert.assertTrue(modalText.contains("Nikoloz"));
        Assert.assertTrue(modalText.contains("Razmadze"));
        Assert.assertTrue(modalText.contains("nika.razmadze68@gmail.com"));
        Assert.assertTrue(modalText.contains("Male"));
        Assert.assertTrue(modalText.contains("551238239"));

        driver.findElement(By.id("closeLargeModal")).click();
    }
}

