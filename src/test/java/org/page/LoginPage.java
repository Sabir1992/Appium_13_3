package org.page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginPage {

    public  static WebDriverWait wait;

    AndroidDriver driver;

    public  LoginPage(AppiumDriver driver){
//        super();
//        Onboard.driver = driver;
//        wait = new WebDriverWait(Onboard.driver, Duration.ofSeconds(10));
//        PageFactory.initElements(Onboard.driver, this);

        //this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
         this.driver = (AndroidDriver) driver;
    }



    @FindBy(id="com.android.permissioncontroller:id/permission_allow_button")
    private WebElement allowButton;

    @FindBy(id="com.azercell.ss.app:id/textInput")
    private WebElement phoneNumber;

    @FindBy(xpath="//android.widget.LinearLayout[@resource-id=\"com.azercell.ss.app:id/textInput\"]" )
    private WebElement phoneNumberInput;



    @FindBy(xpath="//android.widget.FrameLayout[@resource-id=\"com.azercell.ss.app:id/btn_continue\"]")
    private WebElement continueButton;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='com.azercell.ss.app:id/et_confirm_code']")
    private List<WebElement> otpInputs;

    @FindBy(id="com.azercell.ss.app:id/btn_skip")
    private WebElement setUpLaterBtn;

    @FindBy(id="com.azercell.ss.app:id/btn_start_exploring")
    private WebElement exploringBtn;



    public void clickAllow(){
        if(allowButton.isDisplayed()) wait.until(ExpectedConditions.elementToBeClickable(allowButton)).click();
    }

    public void clickPhoneNumberInput(String number){
        wait.until(ExpectedConditions.elementToBeClickable(phoneNumberInput)).click();
        //wait.until(ExpectedConditions.elementToBeClickable(phoneNumberInput)).sendKeys(number);
        // Send numbers via key events
         driver = (AndroidDriver) this.driver;
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_9));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_6));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_8));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_1));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
        driver.pressKey(new KeyEvent(AndroidKey.DIGIT_6));
    }

    public void clickPhoneNumber(){
        wait.until(ExpectedConditions.elementToBeClickable(phoneNumber)).click();
    }

    public void clickSetUpLaterBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(setUpLaterBtn)).click();
    }

    public void clickExploringBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(exploringBtn)).click();
    }



    public String getOTPFromToast() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait for the toast element
            WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.Toast[1]")));

            String toastMessage = toast.getAttribute("name"); // sometimes "text"
            System.out.println("Toast message: " + toastMessage);

            // Extract OTP (6 digits)
            Pattern otpPattern = Pattern.compile("\\b\\d{6}\\b");
            Matcher matcher = otpPattern.matcher(toastMessage);

            if (matcher.find()) {
                String otp = matcher.group(0);
                System.out.println("OTP: " + otp);

                return otp;
            }
            throw new RuntimeException("OTP not found in toast");
        } catch (Exception e) {
            throw new RuntimeException("Toast not found or expired", e);
        }
    }

    public void enterOtp(String otp) {
        for (int i = 0; i < otp.length(); i++) {
            otpInputs.get(i).sendKeys(Character.toString(otp.charAt(i)));
        }
    }

    public void clickContinueButton(){
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }


    public static void enterPasscode(String passcode){
        Map<Character, String> numberToWord = new HashMap<>();
        numberToWord.put('0', "Zero");
        numberToWord.put('1', "One");
        numberToWord.put('2', "Two");
        numberToWord.put('3', "Three");
        numberToWord.put('4', "Four");
        numberToWord.put('5', "Five");
        numberToWord.put('6', "Six");
        numberToWord.put('7', "Seven");
        numberToWord.put('8', "Eight");
        numberToWord.put('9', "Nine");

        for (char digit : passcode.toCharArray()) {
            String word = numberToWord.get(digit);

            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("com.azercell.ss.app:id/btn" + word)));
            button.click();
        }
    }

}
