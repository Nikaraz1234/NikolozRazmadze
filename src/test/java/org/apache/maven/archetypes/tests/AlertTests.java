package org.apache.maven.archetypes.tests;

import io.qameta.allure.*;
import org.apache.maven.archetypes.pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(org.apache.maven.archetypes.utils.AllureTestListener.class)
@Epic("UI Tests")
@Feature("AutomationTesting Alerts")
public class AlertTests extends BaseTest {

    @Test(description = "Prompt alert textbox test")
    @Story("Prompt input and verification")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Nikoloz Razmadze")
    @Description("Triggers the prompt alert, inputs text, accepts, and verifies result label.")
    public void alertWithTextboxTest() {

        AlertsPage page = new AlertsPage(driver)
                .open()
                .goToTextboxTab()
                .openPrompt()
                .typeInPromptAndAccept("Nikoloz Razmadze");

        Assert.assertEquals(page.getResultText(), "Hello Nikoloz Razmadze How are you today");
    }
}
