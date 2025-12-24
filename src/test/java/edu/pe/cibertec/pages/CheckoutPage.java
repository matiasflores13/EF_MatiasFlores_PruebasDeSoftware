package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private WebElement getDireccionField(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Av. Principal 123\")"
                )
        );
    }

    private WebElement getCiudadField(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Lima\")"
                )
        );
    }

    private WebElement getCodPostalField(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"15001\")"
                )
        );
    }

    private WebElement getConfirmButton(){
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(0)"
                )
        );
    }

    public void enterPayMethod(){
        WebElement paymethod = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().text(\"Yape\")"
                        )
                )
        );
        paymethod.click();
    }

    public void clearDireccion(){
        getDireccionField().clear();
    }

    public void clearCiudad(){
        getCiudadField().clear();
    }

    public void clearCodPostal(){
        getCodPostalField().clear();
    }

    public void enterCheckoutInformation(){
        enterPayMethod();
    }

    public void scrollToConfirmButton(){
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().className(\"android.widget.Button\"))"
                )
        );
    }

    public void clickConfirmButton(){
        scrollToConfirmButton();

        WebElement confirm = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.Button\").instance(0)"
                        )
                )
        );
        confirm.click();
    }

    public boolean obtainAdressRequiredMessage(){
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.xpath("//*[contains(@text,'dirección')]")
                    ));
            return true;
        } catch (Exception e){
            return false;
        }
    }
}
