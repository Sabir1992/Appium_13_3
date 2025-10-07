package org.config;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//
//public class Config {
//
//    private String platformName;
//    private String deviceName;
//    private String platformVersion;
//    private String udid;
//    private String appPackage;
//    private String appActivity;
//
//    public Config() {
//        this("Galaxy");
//    }
//
//    public Config(String device) {
//        if (device.equals("Galaxy")) {
//            this.platformName = "Android";
//            this.deviceName = "SM_S721B";
//            this.platformVersion = "15.0";
//            this.udid = "R5CXA178BMN";
//            this.appPackage = "com.asolutions.akart.uat";
//            this.appActivity = "com.azercell.kabinetim.Bahar";
//        }
//    }
//
//    public AppiumDriver configMethod() throws MalformedURLException {
//
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("platformName", platformName);
//        capabilities.setCapability("deviceName", deviceName);
//        capabilities.setCapability("platformVersion", platformVersion);
//        capabilities.setCapability("udid", udid);
//        capabilities.setCapability("automationName", "UiAutomator2");
//        capabilities.setCapability("appPackage", appPackage);
//        capabilities.setCapability("appActivity", appActivity);
//        capabilities.setCapability("noReset", true);
//        capabilities.setCapability("skipUnlock", true);
//        capabilities.setCapability("autoGrantPermissions", true);
//
//        // Make sure /wd/hub is included for Appium 1.22.3
//        return new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
//    }
//}


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Config{

    private String platformName;
    private String deviceName;
    private String platformVersion;
    private String udid;
    private String appPackage;
    private String appActivity;

    public Config() {
        this("Galaxy");
    }

    public Config(String device) {
        if (device.equals("Galaxy")) {
            this.platformName = "Android";
            this.deviceName = "SM_S721B";
            this.platformVersion = "15.0";
            this.udid = "R5CXA178BMN";
            this.appPackage = "com.azercell.ss.app";   //     com.asolutions.akart.uat
            this.appActivity = "com.azercell.kabinetim.activity.Novrus";   //    com.azercell.kabinetim.Bahar
        }else if(device.equals("emulator")){
            this.platformName = "Android";
            this.deviceName = "Android_SDK_built_for_x86";
            this.platformVersion = "13.0";
            this.udid = "emulator-5554";
            this.appPackage = "com.azercell.ss.app";   //     com.asolutions.akart.uat
            this.appActivity = "com.azercell.kabinetim.activity.MainActivity";   //    com.azercell.kabinetim.Bahar
        }
    }


    public AppiumDriver configMethod() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(platformName);
        options.setDeviceName(deviceName);
        options.setPlatformVersion(platformVersion);
        options.setUdid(udid);
        options.setAppPackage(appPackage);
        options.setAppActivity(appActivity);

        options.setAutomationName("UiAutomator2");
        options.setAutoGrantPermissions(true);


        options.setNoReset(true);
        options.setSkipUnlock(true);
        options.setAutoGrantPermissions(true);
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        //URL server = new URL("http://127.0.0.1:4723/wd/hub");  //real device ucun
        URL server = new URL("http://0.0.0.0:4723/wd/hub");  //virtual device ucun

        return new AndroidDriver(server, options);
    }



}