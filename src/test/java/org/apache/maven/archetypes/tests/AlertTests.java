package org.apache.maven.archetypes.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertTests extends BaseTest {

    @Test
    public void alertWithTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.cssSelector("a[href='#Textbox']")).click();

        driver.findElement(By.cssSelector("button[onclick='promptbox()']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Nikoloz Razmadze");
        alert.accept();

        String resultText = driver.findElement(By.id("demo1")).getText();
        Assert.assertEquals(resultText, "Hello Nikoloz Razmadze How are you today");
    }
}