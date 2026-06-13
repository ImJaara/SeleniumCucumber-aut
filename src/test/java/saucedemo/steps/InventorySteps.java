package saucedemo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import saucedemo.pages.InventoryPage;

import java.util.List;
import java.util.Map;

public class InventorySteps {
    InventoryPage InventoryPage = new InventoryPage();

    @And("el usuario obtiene los nombres de los productos en la pagina")
    public void elUsuarioObtieneLosNombresDeTodosLosProductosMostradosEnLaPagina() {
        InventoryPage.getProductsNames();

    }

    @And("se listan {int} productos en total")
    public void seListanProductosEnTotal(int CantProd) {
        InventoryPage.getProductsQuantity(CantProd);
    }

    @And("el usuario agrega al carrito los productos")
    public void elUsuarioAgregaAlCarritoLosProductos(List<Map<String, String>> tabla) {
        InventoryPage.addProductsToCart(tabla);
    }

    @And("el usuario va al carrito y verifica los {int} productos agregados")
    public void elUsuarioVaAlCarritoYVerificaLosProductosAgregados(int cantProd) {
        InventoryPage.goToCart(cantProd);
    }

    @Then("el usuario realiza el checkout")
    public void elUsuarioRealizaElCheckout() throws InterruptedException {
        InventoryPage.elUsuarioRealizaElCheckout();
    }
}
