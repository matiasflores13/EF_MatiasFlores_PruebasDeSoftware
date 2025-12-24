package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public boolean isCatalogPageDisplayed(){
        try{
            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
                    ));
            return  titulo.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public boolean ListadoDeProductosDisponible() {
        List<String> productos = Arrays.asList("Laptop","Mouse","Teclado","Monitor","Polo");

        for (String p : productos) {
            try {
                WebElement titulo = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                AppiumBy.androidUIAutomator(
                                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                                ".scrollIntoView(new UiSelector().textContains(\"" + p + "\"))"
                                )
                        ));
            } catch (Exception e) {
                System.out.println("Producto no encontrado: " + p);
                return false;
            }
        }
        return true;
    }

    /*public boolean ListadoDeProductosDisponible() {
        List<String> productos = Arrays.asList("Laptop", "Mouse", "Teclado","Monitor","Polo","Zapatillas","Casaca","LED","Silla","Mancuernas",
                "Colchoneta","Smartwatch");

        for (String p : productos) {
            try {
                WebElement titulo = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                AppiumBy.androidUIAutomator(
                                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                                ".scrollIntoView(new UiSelector().textContains(\"" + p + "\"))"
                                )
                        ));
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }*/

    public void buscarProducto(String nombreProducto) {
        WebElement searchField=wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.EditText")
        ));
        searchField.click();
        searchField.sendKeys(nombreProducto);
    }

    public boolean productosContienenTexto(String textoBuscado) {
        try {
            List<WebElement> resultados = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath(
                                    "//android.widget.TextView[contains(@text,'" + textoBuscado + "')]"
                            )
                    ));
            return !resultados.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void seleccionaCategoriaElectronica(){
        WebElement category = wait.until(ExpectedConditions.elementToBeClickable((AppiumBy.xpath("//android.widget.TextView[@text=\"Electrónica\"]"))));
        category.click();
    }

    public boolean ListadoDeProductosElectronicos() {
        List<String> productos = Arrays.asList("Laptop", "Mouse", "Teclado","Monitor","Smartwatch");

        for (String p : productos) {
            try {
                WebElement titulo = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                AppiumBy.androidUIAutomator(
                                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                                ".scrollIntoView(new UiSelector().textContains(\"" + p + "\"))"
                                )
                        ));
            } catch (Exception e) {
                System.out.println("Producto NO encontrado: " + p);
                return false;
            }
        }
        return true;
    }

    public void addProductToCart() {

            WebElement addButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(0)"
                            )
                    )
            );

            addButton.click();

            System.out.println("Producto agregado al carrito.");
    }

    public void clickCartTab(){
        WebElement carTab = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.TextView[@text=\"Carrito\"]")
        ));
        carTab.click();
    }

}
