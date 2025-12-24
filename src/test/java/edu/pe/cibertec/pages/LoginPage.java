package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public LoginPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    // LOCALIZADORES DE PANTALLA
    private WebElement getEmailField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        );
    }

    private WebElement getPasswordField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        );
    }

    private WebElement getLoginButton(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(1)"
                )
        );
    }

    // ACCIONES DE LOS ELEMENTOS

    public void enterEmail(String email){
        getEmailField().click();
        getEmailField().clear();
        getEmailField().sendKeys(email);
        driver.hideKeyboard();
    }

    public void enterPassword(String password)
    {
        getPasswordField().click();
        getPasswordField().clear();
        getPasswordField().sendKeys(password);
        driver.hideKeyboard();
    }

    public void clickLoginButton (){
        getLoginButton().click();
    }

    public void login(String email, String password){
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isLoginPageDisplayed(){
        try{
            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Shopping Cart\"]")
                    ));
            return  titulo.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }


    public boolean isAnyLoginErrorVisible() {
        return  isEmailNotRegisteredVisible()
                || isWrongPasswordVisible();
    }

    private boolean isEmailNotRegisteredVisible() {
        try {
            WebElement msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Email no registrado\"]")
                    )
            );
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isWrongPasswordVisible() {
        try {
            WebElement msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Contraseña incorrecta\"]")
                    )
            );
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}


