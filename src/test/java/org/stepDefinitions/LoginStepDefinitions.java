package org.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.config.Config;
import org.config.Onboard;
import org.junit.Assert;
import org.page.HomePage;
import org.page.LoginPage;
import org.report.ExtendManager;
import org.report.ReportHooks;

import java.net.MalformedURLException;

import static org.config.Onboard.driver;

public class LoginStepDefinitions {

    public static LoginPage loginPage;
    public static HomePage homePage;


    @Given("User opens app")
    public void user_opens_app() throws MalformedURLException, InterruptedException {
        try{
            Onboard.login();
//        loginPage.clickAllow();
//        loginPage.clickPhoneNumber();
//        loginPage.clickPhoneNumberInput("509684146");
//        loginPage.clickContinueButton();
//        Thread.sleep(1000);
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver, "User opens app", true, null);
        }catch (Exception e){
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver, "User opens app", false, e);
            throw e;
        }

    }

    @When("User inputs credentials")
    public void user_inputs_credentials() throws InterruptedException {
        try{
            Assert.fail();
            loginPage.enterPasscode("9944");
            homePage.swipeToConfirmButtonDown2(500, 1500, 600);
            homePage.swipeToConfirmButtonDown(900, 1300, 1300,300);
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver, "User inputs credentials", true, null);
//        String otp = loginPage.getOTPFromToast();
//        loginPage.enterOtp(otp);
//        loginPage.clickSetUpLaterBtn();
//        loginPage.clickExploringBtn();
        }catch (Exception e){
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver, "User inputs credentials", false, e);
            throw e;
        }
    }

    @Then("HomePage opens successfully")
    public void homepage_opens_successfully() {
        try{
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver,
                    "HomePage opens successfully", true, null);
        }catch (Exception e){
            ExtendManager.logStepWithScreenshot(ReportHooks.getTest(), driver, "HomePage opens successfully", false, e);
            throw e;
        }
    }
}
