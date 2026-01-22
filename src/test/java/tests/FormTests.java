package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import steps.FormSteps;

@Epic("Forms")
@Feature("Form Tests")
public class FormTests extends BaseTest {

    @Test(description = "Fill form and check modal")
    @Story("Form submit")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Check form submit and modal data")
    public void formTest() {

        FormSteps steps = new FormSteps(driver);

        steps.openPage()
                .fillPersonalDetails("Lika", "Tsulaia", "Lika@gmail.com")
                .selectGender()
                .fillMobile("2120763500")
                .setBirthDate("August", "2005")
                .setSubjectAndHobby("Drawing")
                .setAddress("Georgia, Tbilisi")
                .clickSubmit();

        String modalText = steps.getModalText();

        Assert.assertTrue(modalText.contains("Lika Tsulaia"));
        Assert.assertTrue(modalText.contains("Lika@gmail.com"));
    }
}