package org.config;

import io.appium.java_client.AppiumDriver;
import org.page.HomePage;
import org.page.LoginPage;
import org.stepDefinitions.LoginStepDefinitions;

public class Onboard {

    public static AppiumDriver driver;

    public static void login() {
        try {
            Config config = new Config();
            driver = config.configMethod();
            LoginStepDefinitions.loginPage = new LoginPage(driver);
            LoginStepDefinitions.homePage = new HomePage(driver);
            System.out.println("Login initialized successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to start Appium driver!");
        }
    }
}
