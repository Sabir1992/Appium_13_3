package org.page;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import org.config.Onboard;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {


    public  static WebDriverWait wait;

    AndroidDriver driver;

    public  HomePage(AppiumDriver driver){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        this.driver = (AndroidDriver) driver;
    }


    @FindBy(id="com.azercell.ss.app:id/tv_tariff_value")
    private WebElement balance;






    // (1000, 1300, 1300,300);

    public void swipeToConfirmButtonDown(int startX, int startY, int endY, int endX) throws InterruptedException {
        Thread.sleep(1000);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) Onboard.driver);
        //int endX = startX;
        touchAction.longPress(PointOption.point(startX, startY))
                .moveTo(PointOption.point(endX, endY))
                .release()
                .perform();
    }

    public void swipeToConfirmButtonDown2(int startX, int startY, int endY) throws InterruptedException {
        Thread.sleep(1000);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) Onboard.driver);
        int endX = startX;
        touchAction.longPress(PointOption.point(startX, startY))
                .moveTo(PointOption.point(endX, endY))
                .release()
                .perform();
    }
}
