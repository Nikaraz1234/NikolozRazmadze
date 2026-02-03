package org.apache.maven.archetypes.tests;

import io.qameta.allure.*;
import org.apache.maven.archetypes.pages.PracticeFormPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(org.apache.maven.archetypes.utils.AllureTestListener.class)
@Epic("UI Tests")
@Feature("DemoQA Practice Form")
public class FormTests extends BaseTest {

    @Test(description = "Fill the practice form and verify the modal contains entered data")
    @Story("Submit form and validate modal")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Nikoloz Razmadze")
    @Description("Fills required fields and verifies the submitted values appear in the modal.")
    public void fillFormAndVerifyPopup() {

        PracticeFormPage page = new PracticeFormPage(driver)
                .open()
                .setFirstName("Nikoloz")
                .setLastName("Razmadze")
                .setEmail("nika.razmadze68@gmail.com")
                .selectMale()
                .setMobile("551238239")
                .submit();

        String modalText = page.waitForModalAndGetText();

        Assert.assertTrue(modalText.contains("Nikoloz"));
        Assert.assertTrue(modalText.contains("Razmadze"));
        Assert.assertTrue(modalText.contains("nika.razmadze68@gmail.com"));
        Assert.assertTrue(modalText.contains("Male"));
        Assert.assertTrue(modalText.contains("551238239"));

        page.closeModal();
    }
}
