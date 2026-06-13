package saucedemo.pages;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Fail.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static utils.DriverManager.driver;

public class InventoryPage {
    List<WebElement> productos = driver.findElements(
            By.xpath("//div[@class='inventory_item_name ']"));
    WebElement cartButton = driver.findElement(By.xpath("//div[@class='shopping_cart_container']"));


    public void getProductsNames() {

        int i = 0;

        do {
            System.out.println(productos.get(i).getText());
            i++;
        } while (i < productos.size());
    }

    public void getProductsQuantity(int cantProd) {

        assertTrue(cantProd == productos.size());
        System.out.println(cantProd);
    }

    public void addProductsToCart(List<Map<String, String>> tabla) {
        for (Map<String, String> fila : tabla) {


            String nombreProducto = fila.get("producto");


            String xpathDinamico = String.format("//div[text()='%s']/ancestor::div[@class='inventory_item']//button", nombreProducto);


            WebElement botonAgregar = driver.findElement(By.xpath(xpathDinamico));
            botonAgregar.click();
        }
    }

    public void goToCart(int cantProd) {
        try {

            cartButton.click();

            WebElement CartItemBP = driver.findElement(By.xpath("//div[contains(text(),'Sauce Labs Backpack')]"));
            WebElement CartItemBP2 = driver.findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light')]"));

            // Si lo encuentra, verificamos además que sea visible para el usuario
            assertTrue(CartItemBP.isDisplayed(), "El elemento está en el DOM pero no es visible");
            assertTrue(CartItemBP2.isDisplayed(), "El elemento está en el DOM pero no es visible");

        } catch (NoSuchElementException e) {
            // Si el elemento no existe, Selenium lanza esta excepción y la atrapamos para fallar la prueba con gracia
            fail("El producto 'Sauce Labs Bike Light' no se encontró en el carrito.");
        }
    }

    public void elUsuarioRealizaElCheckout() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='checkout']")));
        checkoutButton.click();
        WebElement inputFirstName = driver.findElement(By.xpath("//input[@id='first-name']"));
        WebElement inputLastName = driver.findElement(By.xpath("//input[@id='last-name']"));
        WebElement inputPostalCode = driver.findElement(By.xpath("//input[@id='postal-code']"));

        inputFirstName.sendKeys("Matias");
        inputLastName.sendKeys("Solis");
        inputPostalCode.sendKeys("12345");

        System.out.println("Valor postal: " + inputPostalCode.getAttribute("value"));
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='continue']")));
        continueButton.click();

        WebElement finishButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='finish']")));
        finishButton.click();

        WebElement h2ThanksMsg = driver.findElement(By.xpath("//h2[@class='complete-header']"));
        String textThanksMsg = h2ThanksMsg.getText();
        assertEquals("Thank you for your order!", textThanksMsg);
    }
}
